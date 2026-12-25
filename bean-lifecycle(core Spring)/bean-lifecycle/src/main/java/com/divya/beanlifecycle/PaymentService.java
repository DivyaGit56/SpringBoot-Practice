package com.divya.beanlifecycle;

import org.springframework.stereotype.Component;

@Component 
public class PaymentService {

    public void pay(){
        System.out.println("Payment Service is called");
    }
}
