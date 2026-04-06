package com.demo.controller;

import com.demo.model.Order;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;

@Controller
public class OrderController {

    @GetMapping("/orders")
    public String showOrders(HttpSession session,
                             ServletContext application,
                             Model model) {

        // Check login
        if (session.getAttribute("loggedUser") == null) {
            return "redirect:/login";
        }

        // Fake data
        List<Order> orders = new ArrayList<>();
        orders.add(new Order("ORD01", "Laptop", 15000000, new Date()));
        orders.add(new Order("ORD02", "Chuột", 300000, new Date()));
        orders.add(new Order("ORD03", "Bàn phím", 800000, new Date()));

        // Request scope
        model.addAttribute("orderList", orders);

        // Application scope (thread-safe)
        synchronized (application) {
            Integer count = (Integer) application.getAttribute("totalViewCount");
            if (count == null) count = 0;
            count++;
            application.setAttribute("totalViewCount", count);
        }

        return "orders";
    }
}