package com.bookstore.controller;

import com.bookstore.entity.Order;
import com.bookstore.entity.User;
import com.bookstore.service.OrderService;
import com.bookstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userService.findByUsername(auth.getName());
    }

    @PostMapping("/create")
    public String createOrder(RedirectAttributes redirectAttributes) {
        try {
            User user = getCurrentUser();
            Order order = orderService.createOrderFromCart(user);
            redirectAttributes.addFlashAttribute("success", "Order created successfully! Order #" + order.getId());
            return "redirect:/payment/process?orderId=" + order.getId();
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/cart";
        }
    }

    @GetMapping("/history")
    public String orderHistory(Model model) {
        User user = getCurrentUser();
        List<Order> orders = orderService.getUserOrders(user);
        model.addAttribute("orders", orders);
        return "order-history";
    }

    @GetMapping("/{id}")
    public String viewOrder(@PathVariable Long id, Model model) {
        User user = getCurrentUser();
        Order order = orderService.getOrderById(id);
        
        if (!order.getUser().getId().equals(user.getId())) {
            return "redirect:/order/history";
        }
        
        model.addAttribute("order", order);
        return "order-details";
    }
}

