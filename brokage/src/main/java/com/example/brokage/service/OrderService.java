package com.example.brokage.service;

import com.example.brokage.entity.Asset;
import com.example.brokage.entity.Customer;
import com.example.brokage.entity.Order;
import com.example.brokage.enums.OrderSide;
import com.example.brokage.enums.OrderStatus;
import com.example.brokage.repository.AssetRepository;
import com.example.brokage.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final AssetRepository assetRepository;

    public Order createOrder(Customer customer, String assetName, OrderSide side, Double size, Double price) {
        Asset tryAsset = assetRepository.findByCustomerAndAssetName(customer, "TRY")
                .orElseThrow(() -> new RuntimeException("Müşteride TRY yok"));

        Asset targetAsset = assetRepository.findByCustomerAndAssetName(customer, assetName)
                .orElse(null);

        if (side == OrderSide.BUY) {
            double requiredTry = size * price;
            if (tryAsset.getUsableSize() < requiredTry) {
                throw new RuntimeException("Yeterli TRY yok.");
            }
            tryAsset.setUsableSize(tryAsset.getUsableSize() - requiredTry);
            assetRepository.save(tryAsset);
        } else {
            if (assetName.equalsIgnoreCase("TRY")) {
                throw new RuntimeException("TRY satılamaz!");
            }
            if (targetAsset == null || targetAsset.getUsableSize() < size) {
                throw new RuntimeException("Yeterli " + assetName + " yok.");
            }
            targetAsset.setUsableSize(targetAsset.getUsableSize() - size);
            assetRepository.save(targetAsset);
        }

        Order order = Order.builder()
                .customer(customer)
                .assetName(assetName)
                .orderSide(side)
                .size(size)
                .price(price)
                .status(OrderStatus.PENDING)
                .createDate(LocalDateTime.now())
                .build();

        return orderRepository.save(order);
    }

    public List<Order> listOrders(Customer customer, LocalDateTime start, LocalDateTime end) {
        if (customer.isAdmin())
            return orderRepository.findByCreateDateBetween(start, end);
        else
            return orderRepository.findByCustomerAndCreateDateBetween(customer, start, end);
    }

    public void cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order bulunamadı"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new RuntimeException("Sadece PENDING order silinebilir");
        }

        if (order.getOrderSide() == OrderSide.BUY) {
            Asset tryAsset = assetRepository.findByCustomerAndAssetName(order.getCustomer(), "TRY")
                    .orElseThrow();
            double iade = order.getSize() * order.getPrice();
            tryAsset.setUsableSize(tryAsset.getUsableSize() + iade);
            assetRepository.save(tryAsset);
        } else {
            Asset asset = assetRepository.findByCustomerAndAssetName(order.getCustomer(), order.getAssetName())
                    .orElseThrow();
            asset.setUsableSize(asset.getUsableSize() + order.getSize());
            assetRepository.save(asset);
        }

        order.setStatus(OrderStatus.CANCELED);
        orderRepository.save(order);
    }

    // Bonus 2: Admin Match
    public void matchOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order bulunamadı"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new RuntimeException("Sadece PENDING order match yapılabilir");
        }

        Asset tryAsset = assetRepository.findByCustomerAndAssetName(order.getCustomer(), "TRY")
                .orElseThrow();
        Asset asset = assetRepository.findByCustomerAndAssetName(order.getCustomer(), order.getAssetName())
                .orElse(Asset.builder()
                        .customer(order.getCustomer())
                        .assetName(order.getAssetName())
                        .size(0.0)
                        .usableSize(0.0)
                        .build());
        if (order.getOrderSide() == OrderSide.BUY) {


            asset.setSize(asset.getSize() + order.getSize());
            asset.setUsableSize(asset.getUsableSize() + order.getSize());

            assetRepository.save(asset);

            tryAsset.setSize(tryAsset.getSize() - order.getPrice() * order.getSize());
            assetRepository.save(tryAsset);
        } else {

            double gelir = order.getSize() * order.getPrice();
            tryAsset.setSize(tryAsset.getSize() + gelir);
            tryAsset.setUsableSize(tryAsset.getUsableSize() + gelir);
            assetRepository.save(tryAsset);
            asset.setSize(asset.getSize() - order.getSize());
            assetRepository.save(asset);
        }

        order.setStatus(OrderStatus.MATCHED);
        orderRepository.save(order);
    }
}
