package com.example.brokage.service;

import com.example.brokage.entity.Asset;
import com.example.brokage.entity.Customer;
import com.example.brokage.repository.AssetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetService {
    private final AssetRepository assetRepository;

    public List<Asset> listAssets(Customer customer) {
        if(customer.isAdmin())
            return assetRepository.findAll();
        else
            return assetRepository.findByCustomer(customer);
    }

    public Asset save(Asset asset) {
        return assetRepository.save(asset);
    }
}
