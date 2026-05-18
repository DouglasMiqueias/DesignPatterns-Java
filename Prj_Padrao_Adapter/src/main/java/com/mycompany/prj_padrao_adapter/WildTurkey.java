package com.mycompany.prj_padrao_adapter;

public class WildTurkey implements Turkey
{

    @Override
    public void gooble() {
        System.out.println("Gobble gobble");
             
                
    }

    @Override
    public void fly() {
        System.out.println("I'm Flying a short distance");
    }
    
    
}
