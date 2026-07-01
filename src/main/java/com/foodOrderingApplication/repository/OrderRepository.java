package com.foodOrderingApplication.repository;

import com.foodOrderingApplication.entity.Order;
import com.foodOrderingApplication.entity.enums.OrderStatus;

import java.util.List;
import java.util.Optional;

public class OrderRepository extends BaseRepository<Order> {
    private static final String FILE_PATH = "data/order.dat";

    public OrderRepository() {
        super(FILE_PATH);
    }

    @Override
    public Optional<Order> findById(Long id) {
        return data.stream().filter(o -> ((Order) o).getId() == id).findFirst();
    }

    public List<Order> getAllCustomerPendingOrders(long customerId) {
        return data.stream().filter(o -> o.getCustomer().getId() == customerId
                && (o.getOrderStatus() == OrderStatus.PLACED || o.getOrderStatus() == OrderStatus.OUT_FOR_DELIVERY
                || o.getOrderStatus() == OrderStatus.PREPARING || o.getOrderStatus() == OrderStatus.READY_FOR_PICKUP))
                .toList();
    }

    public List<Order> findByCustomerId(long customerId) {
        return data.stream().filter(o -> o.getCustomer().getId() == customerId
                && (o.getOrderStatus() == OrderStatus.DELIVERED)).toList();
    }

    public List<Order> findByPartnerId(long id) {
        return data.stream().filter(o -> o.getAssignedPartner().getId() == id).toList();
    }

    public List<Order> findUnassignedOrders() {
        return data.stream().filter(o -> o.getAssignedPartner() == null
                && o.getOrderStatus() == OrderStatus.READY_FOR_PICKUP
                && o.getOrderStatus() != OrderStatus.OUT_FOR_DELIVERY)
                .toList();
    }
}
