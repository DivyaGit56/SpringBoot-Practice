package com.divya.beanlifecycle;

import org.springframework.beans.factory.BeanNameAware;

public class UserService implements BeanNameAware{
        UserService(){
            System.out.println("User Service is called");
        }

        @Override
        public void setBeanName(String name) {
            System.out.println("Bean Name: " + name);
        }
}
