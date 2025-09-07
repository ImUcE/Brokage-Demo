package com.example.brokage.repository;

import com.example.brokage.entity.Asset;
import com.example.brokage.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    List<Asset> findByCustomer(Customer customer);
    List<Asset> findAll();
    Optional<Asset> findByCustomerAndAssetName(Customer customer, String assetName);
}
