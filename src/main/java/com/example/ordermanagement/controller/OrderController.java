package com.example.ordermanagement.controller;

import com.example.ordermanagement.dto.*;
import com.example.ordermanagement.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@GetMapping
	public ResponseEntity<List<OrderResponse>> getAllOrders() {
		return ResponseEntity.ok(orderService.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long id) {
		return ResponseEntity.ok(orderService.findById(id));
	}

	@PostMapping
	public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {
		OrderResponse created = orderService.create(request);
		return ResponseEntity.created(URI.create("/api/v1/orders/" + created.id())).body(created);
	}

	@PutMapping("/{id}")
	public ResponseEntity<OrderResponse> updateOrder(@PathVariable Long id,
			@Valid @RequestBody UpdateOrderRequest request) { //dto
		return ResponseEntity.ok(orderService.update(id, request));  //service
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteOrder(@PathVariable Long id) {
		orderService.delete(id);
	}
}
