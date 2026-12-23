package javaoopproject;

public class main {
    public static void main(String[] args){
        Student student1 = new Student("Subbu",18,3.9,true);
        Student student2 = new Student ("Isu",18,4.0,true);
        
        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.gpa);
        System.out.println(student1.isEnrolled);
        

        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.gpa);
        System.out.println(student2.isEnrolled);

        student1.study();
        student2.study();




    }

    
}
