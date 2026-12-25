package com.divya.beanlifecycle;

import java.util.HashMap;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

// This class implements InitializingBean(a way to define initialization callback) to perform initialization logic after all properties are set
// initialization callback is used to perform intialization task after creating bean but before using it. It is called after the bean properties have been set by the Spring container.
@Component
public class CartService  {
   HashMap<Integer, String> cartItems;
    CartService(){
        cartItems = new HashMap<>();
        System.out.println("Cart Service is called");
    }


 // when you implement InitializingBean, you need to override the afterPropertiesSet() method. This method will be called by the Spring container after all the properties of the bean have been set. You can perform any initialization logic inside this method.
    // @Override
    // public void afterPropertiesSet() throws Exception {
    //     System.out.println("Initialization callback");
    //     cartItems.put(1, "Item 1");
    //     cartItems.put(2, "Item 2");
    //     System.out.println("Cart Service is initialized");
    // }


    //when you specify an initMethod in the @Bean annotation, Spring will call the specified method after the bean is created and dependencies are injected. In this case, the start() method will be called after the CartService bean is created.
    public void start() {
        System.out.println("Initialization callback");
        cartItems.put(1, "Item 1");
        cartItems.put(2, "Item 2");
        System.out.println("Cart Service is initialized");
    }

    public void addToCart(int itemId, String itemName) {
        cartItems.put(itemId, itemName);
        System.out.println("Item added to cart: " + itemName);
    }
    public String getValues(int key ) {
        return cartItems.get(key);
    }
}
