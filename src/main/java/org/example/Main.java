package org.example;

import quack.QuackBehaviour;
import quack.RealQuack;
import quack.squeek;

public class Main {
    public static void main(String[] args) {

        Duck cityduck= new CityDuck();
        Duck wd= new WildDuck();
        wd.display();
        cityduck.display();
        QuackBehaviour x= new squeek();


      wd.performQuack();
      wd.setQuackb(x);
        wd.performQuack();

    }





}