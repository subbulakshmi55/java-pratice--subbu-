package javaproject3;
import java.util.Arrays;
public class demo29 {
    public static void main(String[] args){
        //SORTING AN ARRAY
        String[] Students={"Subbu","Thari","Snikdha","Dhana","Varsha","Visalini","Rithika"};
        Arrays.sort(Students);
        //fill method
        Arrays.fill(Students,"Ghanshee");
        for(String Student:Students){
            System.out.print(Student + " ");
        }
    
        
    }
    
}
