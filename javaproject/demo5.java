package javaproject;

public class demo5 { 
    public static void main(String[] args){
        //LOGICAL OPERATORS

        int temp=50;
        boolean isSunny=false;
        if(temp<=40 && isSunny){
            System.out.println("The weather is sunny!");
        }else if(temp<=40){
            System.out.println("The weather is too hot outside!");
        }else{
            System.out.println("I dont know how the weather is");
        }
    }
    
}
