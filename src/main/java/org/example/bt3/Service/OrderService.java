package org.example.bt3.Service;

import org.example.bt3.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public Page<Order> getOrders(Long userId, String status, int page, int size, String sortBy, String direction) {
        if (!sortBy.equals("createdDate") && !sortBy.equals("totalAmount")) {
            sortBy = "createdDate";
        }
        Sort sort = direction.equalsIgnoreCase("asc") ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        if (status == null || status.equalsIgnoreCase("ALL")) {
            return orderRepository.findByUserId(userId, pageable);
        }
        return orderRepository.findByUserIdAndStatus(userId, status, pageable);
    }
}