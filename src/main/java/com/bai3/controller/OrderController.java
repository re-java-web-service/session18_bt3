package com.bai3.controller;

import com.bai3.dto.OrderRequest;
import com.bai3.entity.Order;
import com.bai3.entity.User;
import com.bai3.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // 1. Đặt hàng (chỉ CUSTOMER)
    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequest request,
                                             @AuthenticationPrincipal User currentUser) {
        // @AuthenticationPrincipal giúp lấy thông tin User đang login hiện tại
        Order order = orderService.createOrder(request, currentUser);
        return ResponseEntity.ok(order);
    }

    // 2. Xem lịch sử đơn của bản thân (chỉ CUSTOMER)
    @GetMapping("/my")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<List<Order>> getMyOrders(@AuthenticationPrincipal User currentUser) {
        List<Order> orders = orderService.getMyOrderHistory(currentUser);
        return ResponseEntity.ok(orders);
    }

    // 3. Xem tất cả đơn (chỉ STAFF và ADMIN)
    @GetMapping
    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    // 4. Cập nhật trạng thái đơn (chỉ STAFF)
    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<Order> updateStatus(@PathVariable Long id, @RequestParam String status) {
        Order updatedOrder = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(updatedOrder);
    }
}