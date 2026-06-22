package com.bai3.repo;


import com.bai3.entity.Order;
import com.bai3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    // Tìm lịch sử đơn hàng của một User cụ thể
    List<Order> findByUser(User user);
}
