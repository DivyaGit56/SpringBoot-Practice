package com.divya.beanlifecycle;

import org.springframework.stereotype.Component;


@Component 
public class OrderServices {

    private PaymentService paymentService;
    OrderServices(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    public void orderService(){
        System.out.println("Order Service is called");
        paymentService.pay();
    }
}
