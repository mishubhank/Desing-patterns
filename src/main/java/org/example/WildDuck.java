package org.example;
import quack.RealQuack;
import flyStrategy.noFly;


public class WildDuck extends Duck {

    public WildDuck(){

        flyb= new noFly();
        quackb= new RealQuack();
    }
    @Override
    public void display() {
        System.out.println("hi imma wild duck");
    }
}
