package com.example.ordermanagement.repository;

import com.example.ordermanagement.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<CustomerOrder, Long> { }
