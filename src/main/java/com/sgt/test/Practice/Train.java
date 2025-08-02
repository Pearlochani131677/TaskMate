package com.sgt.test.Practice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//Train can start only after engine is started
@Component
public class Train {
    Engine e;

    @Autowired
    Train(Engine e){
        this.e=e;
    }
    public void start(){
        //Tight Coupling
        //Engine e=new Engine();
        e.start();
        System.out.println("Train is started");

    }
}