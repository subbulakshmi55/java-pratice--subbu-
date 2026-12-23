package javaoopproject3;

public class main {
    public static void main(String[] args){
        Teacher teacher1 = new Teacher("Parimala",40,25.000,15);
        Teacher teacher2 = new Teacher("Subha",45,27.000,12);

        System.out.println(teacher1.name);
        System.out.println(teacher1.age);
        System.out.println(teacher1.salary);
        System.out.println(teacher1.yearsOfExperience);

        System.out.println(teacher2.name);
        System.out.println(teacher2.age);
        System.out.println(teacher2.salary);
        System.out.println(teacher2.yearsOfExperience);

        teacher1.doing();
        teacher2.doing();


    }
    
}
