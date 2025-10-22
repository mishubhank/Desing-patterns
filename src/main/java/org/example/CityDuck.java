package org.example;

import quack.squeek;
import flyStrategy.jetFly;

public class CityDuck  extends Duck {

     public  CityDuck() {
         flyb=new jetFly();
         quackb= new squeek();
     }

    @Override
    public void display() {
        System.out.println("HI imma city duck");
    }
}
