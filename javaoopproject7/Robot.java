package javaoopproject7;

public class Robot {
    String name;
    int speed;
    int battery;

    Robot(){
        this.name="Unkown";
        this.speed=0;
        this.battery=0;
    }
    Robot(String name){
        this.name=name;
        this.speed=60;
        this.battery=78;
    }
    Robot(String name,int speed){
        this.name=name;
        this.speed=speed;
        this.battery=89;
    }
    Robot(String name,int speed,int battery){
        this.name=name;
        this.speed=speed;
        this.battery=battery;
    }
    void move(){
        System.out.println(this.name +" "+"is moving flawlessly!");
    }
    
}
