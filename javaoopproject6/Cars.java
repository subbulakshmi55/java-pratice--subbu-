package javaoopproject6;

public class Cars {
    String model;
    String color;

    Cars(String model,String color){
        this.model=model;
        this.color=color;
    }
    void drive(){
        System.out.println("YOU DRIVE "+this.color+" "+this.model);
    }
    
}
