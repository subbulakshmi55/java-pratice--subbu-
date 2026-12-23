package javaproject3;

public class demo28 {
    public static void main(String[] args){

        //ARRAYS= can store collection of values of same data type
        String[] vegies = {"Tomato","Potato","Beans","Carrot","Peas"};
        vegies[0]="Cabbage";
        System.out.println(vegies[0]);
        for(int i=0;i<vegies.length;i++){
            System.out.println(vegies[i]);
        }
        //ENHANCED FOR LOOP
        for(String vegie:vegies){
            System.out.println(vegie);
        }

    }
    
}
