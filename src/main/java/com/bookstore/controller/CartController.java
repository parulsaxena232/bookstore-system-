package com.bookstore.controller;

import com.bookstore.dto.CartItemDto;
import com.bookstore.entity.User;
import com.bookstore.service.CartService;
import com.bookstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userService.findByUsername(auth.getName());
    }

    @GetMapping
    public String viewCart(Model model) {
        User user = getCurrentUser();
        List<CartItemDto> cartItems = cartService.getCartItems(user);
        BigDecimal total = cartService.getCartTotal(user);

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
        return "cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long bookId,
                           @RequestParam(defaultValue = "1") Integer quantity,
                           RedirectAttributes redirectAttributes) {
        try {
            if (quantity == null || quantity <= 0) {
                redirectAttributes.addFlashAttribute("error", "Quantity must be greater than 0");
                return "redirect:/books";
            }
            
            User user = getCurrentUser();
            cartService.addToCart(user, bookId, quantity);
            redirectAttributes.addFlashAttribute("success", "Book added to cart successfully!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/books";
    }

    @PostMapping("/update/{id}")
    public String updateCartItem(@PathVariable Long id,
                                 @RequestParam Integer quantity,
                                 RedirectAttributes redirectAttributes) {
        try {
            if (quantity == null || quantity <= 0) {
                redirectAttributes.addFlashAttribute("error", "Quantity must be greater than 0");
                return "redirect:/cart";
            }
            
            User user = getCurrentUser();
            cartService.updateCartItemQuantity(user, id, quantity);
            redirectAttributes.addFlashAttribute("success", "Cart updated successfully!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/cart";
    }

    @PostMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id,
                                RedirectAttributes redirectAttributes) {
        try {
            User user = getCurrentUser();
            cartService.removeFromCart(user, id);
            redirectAttributes.addFlashAttribute("success", "Item removed from cart successfully!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/cart";
    }
}

