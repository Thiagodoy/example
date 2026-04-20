package com.natixis.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.natixis.example.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    
}
