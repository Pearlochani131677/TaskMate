package com.sgt.test;

public class Traveller {
    //car aur bike k saath tightly coupled
    //Ek change karne k liye bahut jagah code me changes karne padte hai
//    Bike c;
//    public void startjourney(){
//        c=new Bike();
//        c.move();

        //Main's new responsibility is to make an onjct and be tightly coupled with car and bike
    //Solution for this is:
        //After creating Vehicle interface,we implemented polymorphism that is traveller became loosely coupled with any of the classes ,main will handle to create the objects
    //dependency injection - dependency pf type vehicle is getting injected by main to class traveller via constructor
        Vehicle c;
        Traveller(Vehicle b){
            this.c=b;
        }
        public void startjourney(){
            c.move();
        }
    }
//}
