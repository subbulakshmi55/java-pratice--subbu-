package javaoopproject3;

public class Teacher {
    String name;
    int age;
    double salary;
    int yearsOfExperience;

    Teacher(String name,int age,double salary,int yearsOfExperience){
        this.name=name;
        this.age=age;
        this.salary=salary;
        this.yearsOfExperience=yearsOfExperience;
    }
    void doing(){
        System.out.println(this.name + " " + "is always so lazy!");
        System.out.println(this.name + " " + "is always so rude!");
    }
    
}
