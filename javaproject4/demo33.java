package javaproject4;
public class demo33 {
    public static void main(String[] args){
        //SEARCHING AN ELEMENT IN AN ARRAY
        int[] numbers={1,9,8,5,4,0};
        int target=7;
        boolean isFound=false;
        for(int i=0;i<numbers.length;i++){
            if(target==numbers[i]){
                System.out.println("THE INDEX OF THE TARGET NUMBER IS:" + i);
                isFound=true;
                break;
            }
        }if(!isFound){
            System.out.println("ELEMENT IS NOT FOUND!");
        }
    }
    
}
