package javaproject5;
import java.util.Scanner;
public class demo40 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        //JAVA QUIZ GAME
        String[] questions={"1.WHEN WAS JAVA CREATED?",
                            "2.WHO IS THE CREATOR OF JAVA?",
                            "3.WHAT WAS JAVA'S MAIN ADVANTAGE?",
                            "4.WHAT DOES JAVA USE?",
                            "5.WHAT DOES THE LOGO OF JAVA REPRESENT?"};
        String[][] options={{"1.2000","2.2026","3.1995"},
                            {"1.Gordan Ramsay","2.James Gosling","3.Guido Van Rossum"},
                            {"1.Speed & Flexibility","2.Code readability","3.Resuability of code"},
                            {"1.Both compiler & Interpretor","2.Only Compiler","3.Only Interpretor"},
                            {"1.Monkey","2.Coffee cup","3.Snake"}}; 
        
        int[] answers={3,2,3,1,2};                  
        int score=0;
        int guess;
        System.out.println("**************************");
        System.out.println("WELCOME TO JAVA QUIZ GAME!");
        System.out.println("**************************");

        for(int i=0;i<questions.length;i++){
            System.out.println(questions[i]);
            for(String option : options[i]){
                System.out.println(option);
            }
            System.out.print("ENTER YOUR GUESS: ");
            guess=scanner.nextInt();
            if(guess==answers[i]){
                System.out.println("*********");
                System.out.println("CORRECT!");
                System.out.println("*********");
                score++;
            }else{
                System.out.println("******");
                System.out.println("WRONG!");
                System.out.println("******");
            }
            
        }System.out.println("YOUR FINAL SCORE WILL BE:" + score + " OUT OF " + questions.length);
        scanner.close();
        

    }
    
}
