package javaproject4;

public class demo36 {
    public static void main(String[] args){
        System.out.println(average(44,55,66.6,999.99));


    }static double average(double...numbers){
        int sum=0;
        for(double number:numbers){
            sum+=number;
        }return sum/numbers.length;
    }
    
}
