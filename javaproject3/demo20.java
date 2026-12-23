package javaproject3;

public class demo20 {
    public static void main(String[] args){
        //PARAMETERS AND ARGUMENTS
        String name="Subbu";
        int age=18;
        happybirthday(name,age);


    }
    static void happybirthday(String name,int age){
        System.out.println("HAPPY BIRTHDAY TO YOU~");
        System.out.printf("HAPPY BIRTHDAY DEAR %s! \n" , name);
        System.out.printf("YOU ARE NOW %d years old! \n" , age);
    }
    
}
