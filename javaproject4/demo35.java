package javaproject4;

public class demo35 {
    public static void main(String[] args){
        // varargs = allow a method to accept a varying # of arguments
        //           makes methods more flexible,no need for overload methods
        //            java will pack the arguments into an array ...(ellipsis)
       System.out.println(add(1,5,7,9));

    }static int add(int...numbers){
        int sum=0;
        for(int number:numbers){
            sum+=number;
        }
        return sum;
    }
    
}
