package com.bookstore.controller;

import com.bookstore.dto.PaymentDto;
import com.bookstore.entity.Order;
import com.bookstore.entity.Payment;
import com.bookstore.entity.User;
import com.bookstore.service.OrderService;
import com.bookstore.service.PaymentService;
import com.bookstore.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userService.findByUsername(auth.getName());
    }

    @GetMapping("/process")
    public String showPaymentForm(@RequestParam Long orderId, Model model) {
        User user = getCurrentUser();
        Order order = orderService.getOrderById(orderId);

        if (!order.getUser().getId().equals(user.getId())) {
            return "redirect:/order/history";
        }

        if (order.getPayment() != null) {
            return "redirect:/order/" + orderId;
        }

        PaymentDto paymentDto = new PaymentDto();
        paymentDto.setOrderId(orderId);

        model.addAttribute("payment", paymentDto);
        model.addAttribute("order", order);
        return "payment";
    }

    @PostMapping("/process")
    public String processPayment(@Valid @ModelAttribute("payment") PaymentDto paymentDto,
                                BindingResult result,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        User user = getCurrentUser();
        Order order = orderService.getOrderById(paymentDto.getOrderId());
        
        // Verify order belongs to user
        if (!order.getUser().getId().equals(user.getId())) {
            redirectAttributes.addFlashAttribute("error", "Unauthorized access to order");
            return "redirect:/order/history";
        }
        
        if (result.hasErrors()) {
            model.addAttribute("order", order);
            model.addAttribute("payment", paymentDto);
            return "payment";
        }

        try {
            Payment payment = paymentService.processPayment(paymentDto, user.getId());
            redirectAttributes.addFlashAttribute("success", "Payment processed successfully! Order #" + payment.getOrder().getId());
            return "redirect:/order/" + payment.getOrder().getId();
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("order", order);
            model.addAttribute("payment", paymentDto);
            return "payment";
        }
    }
}

