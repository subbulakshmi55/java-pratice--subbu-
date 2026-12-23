package javaoopproject7;

public class main {
    public static void main(String[] args){
        Robot robo1 = new Robot();
        Robot robo2 = new Robot("CyborgG");
        Robot robo3 = new Robot("MechorgG",60);
        Robot robo4 = new Robot("StarborgG",80,100);

        System.out.println(robo1.name);
        System.out.println(robo1.speed);
        System.out.println(robo1.battery);

        System.out.println(robo2.name);
        System.out.println(robo2.speed);
        System.out.println(robo2.battery);

        System.out.println(robo3.name);
        System.out.println(robo3.speed);
        System.out.println(robo3.battery);

        System.out.println(robo4.name);
        System.out.println(robo4.speed);
        System.out.println(robo4.battery);

       robo1.move();
       robo2.move();
       robo3.move();
       robo4.move();
    }
    
}
