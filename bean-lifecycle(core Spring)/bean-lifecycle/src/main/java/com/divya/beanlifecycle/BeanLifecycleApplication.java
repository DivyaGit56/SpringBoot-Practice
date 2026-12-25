
package com.divya.beanlifecycle;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanLifecycleApplication {

    public static void main(String[] args) {

        // Create IoC container
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve CartService bean
        CartService cartService = context.getBean(CartService.class);

        // Add an item
        cartService.addToCart(3, "Laptop");

        // Close container
        context.close();
    }
}


