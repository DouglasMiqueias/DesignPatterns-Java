package com.mycompany.prj_padrao_adapter;

public class Prj_Padrao_Adapter {

    public static void main(String[] args) 
    {
        Duck duck = new MallardDuck();
        
        Turkey turkey = new WildTurkey();
        Duck turkeyAdapter = new TurkeyAdapter(turkey);
        
        System.out.println("The Turkey says...");
        turkey.gooble();
        turkey.fly();
        
        System.out.println("The Duck says...");
        testDuck(turkeyAdapter);
    }
    
    static void testDuck(Duck duck){
        duck.quack();
        duck.fly();
    }
}
