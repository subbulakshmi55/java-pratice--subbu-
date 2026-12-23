import java.util.Scanner;
public class demo59 {
    public static void main(String[] args){
        //MULTIPLICATION TABLE
        Scanner scanner=new Scanner(System.in);
        int number=0;
        System.out.print("ENTER THE NUMBER FOR MULTIPLICATION TABLE:");
        number=scanner.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(i+"*"+number+"="+i*number);
        }

    }
    
}
