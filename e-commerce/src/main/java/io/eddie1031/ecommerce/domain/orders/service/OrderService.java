package io.dnlwjtud.ecommerce.domain.orders.service;

import io.dnlwjtud.ecommerce.domain.orders.model.entity.OrderItem;
import io.dnlwjtud.ecommerce.domain.orders.model.entity.Orders;
import io.dnlwjtud.ecommerce.domain.orders.model.vo.CreateOrderRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;

import java.time.LocalDateTime;

public interface OrderService {

    Orders createOrder(String accountCode, CreateOrderRequest request);

    Orders getOrder(String accountCode, String orderCode);

    Orders getOrderByCode(String code);

    Orders completeOrder(String accountCode, String orderCode);
    Orders cancelOrder(String accountCode, String orderCode);

    Page<Orders> getOrders(String accountCode, Pageable pageable);

    Slice<OrderItem> findAllEligibleSettlements(LocalDateTime startDate, LocalDateTime endDate, Pageable pageable);

}
