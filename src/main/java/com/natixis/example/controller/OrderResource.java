package com.natixis.example.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.natixis.example.model.Order;
import com.natixis.example.service.OrderService;

import lombok.RequiredArgsConstructor;




@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderResource {
    
    private final OrderService service;    
   
    @PostMapping
    public ResponseEntity<String> post(@RequestBody Order request) {
        service.order(request);
        return ResponseEntity.ok("OK");
    }
    
    @GetMapping
    public ResponseEntity<List<Order>> getMethodName() {
        return ResponseEntity.ok(service.getAllOrders());
    }

}
