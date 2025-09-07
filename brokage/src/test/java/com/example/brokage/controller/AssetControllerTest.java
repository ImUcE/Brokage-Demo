package com.example.brokage.controller;

import com.example.brokage.entity.Asset;
import com.example.brokage.entity.Customer;
import com.example.brokage.service.AssetService;
import com.example.brokage.service.SecurityService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AssetControllerTest {

    @Test
    void testListAssets_success() throws Exception {
        AssetService assetService = Mockito.mock(AssetService.class);
        SecurityService securityService = Mockito.mock(SecurityService.class);

        AssetController controller = new AssetController(assetService, securityService);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        Customer customer = new Customer();
        customer.setId(1L);
        customer.setUsername("alice");

        Asset asset = Mockito.mock(Asset.class);
        when(asset.getAssetName()).thenReturn("TRY");
        when(asset.getSize()).thenReturn(1000.0);
        when(asset.getUsableSize()).thenReturn(1000.0);

        when(securityService.canAccessCustomerData(1L)).thenReturn(true);
        when(securityService.getCurrentCustomer()).thenReturn(customer);
        when(assetService.listAssets(customer)).thenReturn(Collections.singletonList(asset));

        mockMvc.perform(get("/assets").param("customerId", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].assetName").value("TRY"));
    }


}
