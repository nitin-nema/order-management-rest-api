package com.example.ordermanagement.service;

import com.example.ordermanagement.dto.*;
import com.example.ordermanagement.entity.CustomerOrder;
import com.example.ordermanagement.exception.OrderNotFoundException;
import com.example.ordermanagement.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class OrderService {
    private final OrderRepository repository;
    public OrderService(OrderRepository repository) {
    	this.repository = repository; 
    	}

    
// Get all orders
    
    @Transactional(readOnly = true)
    public List<OrderResponse> findAll() {
    	return repository.findAll().stream().map(this::toResponse).toList(); 
    	
    	// .map(order -> toResponse(order))
    	}

    @Transactional(readOnly = true)
    public OrderResponse findById(Long id) { return toResponse(getOrder(id)); }

    public OrderResponse create(CreateOrderRequest request) {
        CustomerOrder order = new CustomerOrder(request.customerName(), 
        		request.productName(), 
        		request.amount());
        return toResponse(repository.save(order));
    }

    public OrderResponse update(Long id, UpdateOrderRequest request) {
        CustomerOrder order = getOrder(id);
        order.setCustomerName(request.customerName());
        order.setProductName(request.productName());
        order.setAmount(request.amount());
        return toResponse(repository.save(order));  //mapper and repostiorty layer
    }

    public void delete(Long id) { repository.delete(getOrder(id)); }

    private CustomerOrder getOrder(Long id) {
        return repository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
    }
    private OrderResponse toResponse(CustomerOrder order) {
        return new OrderResponse(order.getId(), order.getCustomerName(), order.getProductName(),
                order.getAmount(), order.getStatus(), order.getCreatedAt());
    }
}
