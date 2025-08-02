package com.sgt.test.Practice;

import org.springframework.stereotype.Component;

@Component  //// Marks this class as a Spring-managed component
public class Engine {
    public void start(){
        System.out.println("Engine is started");
    }
}
