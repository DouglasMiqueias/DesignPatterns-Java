package com.mycompany.prj_padrao_adapter;

public class MallardDuck implements Duck 
{

    @Override
    public void quack() {
        System.out.println("Quack");
    }

    @Override
    public void fly() {
        System.out.println("I'm Flying");
    }
    
    
    
}
