package com.natixis.example.service;

import org.springframework.stereotype.Service;

import com.natixis.example.model.Order;

@Service
public class StockService {

    private static int COUNTER = 1;

    public void updateStock(Order order){

        if(COUNTER % 2 == 0){
            throw new RuntimeException();
        }
        COUNTER ++;

    }

    
}
