package javaproject3;
import java.util.Random;
import java.util.Scanner;
public class demo27 {
    public static void main(String[] args){
        //DICE ROLLING PROGRAM USING ASCII ART
        int numOfDice;
        int total=0;
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();
        System.out.print("Enter the # of dice:");
        numOfDice=scanner.nextInt();
        if(numOfDice>0){
            for(int i=0;i<numOfDice;i++){
                int roll=random.nextInt(1,4);
                die(roll);
                System.out.println("YOU HAVE ROLLED:" + roll);
                total+=roll;

            }System.out.println("THE TOTAL WILL BE:"+ total);

        }else{
            System.out.print("NUMBER OF DICE SHOULD BE GREATER THAN ZERO!");
        }
        scanner.close();

    }
    static void die(int roll){
        String dice1="""
                 _______
                |       |
                |   ●   |
                |_______|
                
                """;
        String dice2="""
                 _______
                |  ●    |
                |     ● |
                |_______|
                
                """;
                String dice3="""
                 _______
                |  ●    |
                |    ●  |
                |     ● |
                |_______|
                
                """;
                switch(roll){
                    case 1 -> System.out.println(dice1);
                    case 2 -> System.out.println(dice2);

                }
                
         
                

    }
    
}
