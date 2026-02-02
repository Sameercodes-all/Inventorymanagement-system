package project.intern.Inventorysys.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import project.intern.Inventorysys.models.Order;
import project.intern.Inventorysys.models.Product;
import project.intern.Inventorysys.models.User;
import project.intern.Inventorysys.repository.OrderRepository;
import project.intern.Inventorysys.repository.ProductRepository;
import project.intern.Inventorysys.repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    // List all orders (admin)
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderRepository.findAll());
    }

    // Place an order (user)
    @PostMapping
    public ResponseEntity<Order> placeOrder(@Valid @RequestBody List<Long> productIds,
                                            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Product> products = productRepository.findAllById(productIds);

        if (products.isEmpty()) throw new RuntimeException("No products selected");

        double total = products.stream().mapToDouble(Product::getPrice).sum();

        Order order = Order.builder()
                .user(user)
                .products(products)
                .totalAmount(total)
                .build();

        orderRepository.save(order);

        return ResponseEntity.ok(order);
    }

    // Get user's orders
    @GetMapping("/my")
    public ResponseEntity<List<Order>> getUserOrders(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Order> orders = orderRepository.findAll().stream()
                .filter(o -> o.getUser().getId().equals(user.getId()))
                .toList();

        return ResponseEntity.ok(orders);
    }
}

