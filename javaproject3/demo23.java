package javaproject3;

public class demo23 {
    public static void main(String[] args){
        int age=16;
        if(ageCheck(age)){
            System.out.println("You may sign up!");
        }else{
            System.out.println("You cannot sign up!");
        }

    }
    static boolean ageCheck(int age){
        if(age>=18){
            return true;
        }else{
            return false;
        }


    }
    
}
