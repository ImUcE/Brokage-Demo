package com.example.brokage.service;

import com.example.brokage.entity.Asset;
import com.example.brokage.entity.Customer;
import com.example.brokage.repository.AssetRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class AssetServiceTest {

    @Test
    void testListAssets() {
        AssetRepository assetRepository = Mockito.mock(AssetRepository.class);
        AssetService assetService = new AssetService(assetRepository);

        Customer customer = new Customer();
        customer.setId(1L);

        Asset asset = Mockito.mock(Asset.class);
        when(asset.getAssetName()).thenReturn("TRY");

        when(assetRepository.findByCustomer(customer)).thenReturn(Collections.singletonList(asset));

        List<Asset> result = assetService.listAssets(customer);

        assertEquals(1, result.size());
        assertEquals("TRY", result.get(0).getAssetName());
    }
}
