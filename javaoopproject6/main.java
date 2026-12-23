package javaoopproject6;

public class main {
    public static void main(String[] args){
        Cars car1= new Cars("MUSTANG","YELLOW");
        Cars car2=new Cars("FORD","PINK");
        Cars car3=new Cars("CORVETTE","PURPLE");

        Cars[] cars={car1,car2,car3};
        for(Cars car:cars){
            car.drive();
            
        }
    }
    
}
