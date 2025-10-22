package org.example;
import flyStrategy.FlyBehaviour;
import quack.QuackBehaviour;
public abstract class Duck {
    protected FlyBehaviour flyb;
     protected  QuackBehaviour quackb;


     public  void setFlyb(FlyBehaviour flyb){
         this.flyb=flyb;
     }
    public  void setQuackb( QuackBehaviour quackb){
        this.quackb=quackb;
    }
    public void  perfromFly(){
         flyb.fly();
    }
    public void performQuack(){
         quackb.quack();
    }
    public abstract void display();
}
