package com.example.brokage.controller;

import com.example.brokage.entity.Asset;
import com.example.brokage.entity.Customer;
import com.example.brokage.service.AssetService;
import com.example.brokage.service.SecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assets")
@RequiredArgsConstructor
public class AssetController {

    private final AssetService assetService;
    private final SecurityService securityService;

    @GetMapping
    public List<Asset> listAssets(@RequestParam Long customerId) {
        if (!securityService.canAccessCustomerData(customerId)) {
            throw new RuntimeException("Yetkiniz yok");
        }
        Customer current = securityService.getCurrentCustomer();
        return assetService.listAssets(current);
    }
}
