package com.example.store.controller;

import com.example.store.model.*;
import com.example.store.repository.OrderRepository;
import com.example.store.repository.UserRepository;
import com.example.store.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    private User currentUser(UserDetails principal) {
        return userRepository.findByUsername(principal.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @GetMapping
    public String checkoutPage(@AuthenticationPrincipal UserDetails principal, Model model) {
        User user = currentUser(principal);
        List<CartItem> items = cartService.getCartItems(user);
        if (items.isEmpty()) {
            return "redirect:/cart";
        }
        model.addAttribute("cartItems", items);
        model.addAttribute("total", cartService.getCartTotal(user));
        return "checkout";
    }

    @PostMapping("/place")
    public String placeOrder(@AuthenticationPrincipal UserDetails principal,
                              @RequestParam String shippingAddress,
                              Model model) {
        User user = currentUser(principal);
        List<CartItem> items = cartService.getCartItems(user);
        if (items.isEmpty()) {
            return "redirect:/cart";
        }

        Order order = new Order();
        order.setUser(user);
        order.setShippingAddress(shippingAddress);

        BigDecimal total = BigDecimal.ZERO;
        for (CartItem ci : items) {
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProduct(ci.getProduct());
            oi.setQuantity(ci.getQuantity());
            oi.setPriceAtPurchase(ci.getProduct().getPrice());
            order.getOrderItems().add(oi);
            total = total.add(ci.getSubtotal());
        }
        order.setTotalAmount(total);

        orderRepository.save(order);
        cartService.clearCart(user);

        model.addAttribute("order", order);
        return "order-confirmation";
    }
}
