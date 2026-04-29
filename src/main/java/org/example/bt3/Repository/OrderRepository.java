package org.example.bt3.Repository;


import org.springframework.core.annotation.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.print.Pageable;

public interface OrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findByUserIdAndStatus(Long userId, String status, Pageable pageable);
    Page<Order> findByUserId(Long userId, Pageable pageable);
}
