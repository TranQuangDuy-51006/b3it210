package org.example.bt3.controller;

import org.example.bt3.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping
    public String getOrders(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "ALL") String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdDate") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            Model model
    ) {
        if (page < 0) {
            page = 0;
        }

        Page<Order> orderPage = orderService.getOrders(userId, status, page, size, sortBy, direction);
        if (page >= orderPage.getTotalPages()) {
            page = orderPage.getTotalPages() - 1;
            if (page < 0) page = 0;

            orderPage = orderService.getOrders(userId, status, page, size, sortBy, direction);
        }

        model.addAttribute("orders", orderPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", orderPage.getTotalPages());
        model.addAttribute("status", status);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);

        return "order-list"; // thymeleaf
    }
}
