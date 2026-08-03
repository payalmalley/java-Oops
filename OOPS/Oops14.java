//School System complete: abstract Person → Teacher, Student. Gradable interface. Enrollment class. Static total count. Full encapsulation
package OOPS;
abstract class person{
   private String name;
    private int age;
    static int totalcount=0;
    person(String name,int age){
        this.name=name;
        this.age=age;
        totalcount++;
    }
    public String getName() {
        return name;
    }
    public int getage() {
        return age;
    }
    
    
   abstract void display();
}
interface graddable{
    void grade();
}
interface nongraddable{
    void nongrade();
}
class Teacher extends person implements nongraddable{
    int enrollmentid;private double salary; 
    Teacher(String name,int age,int enrollmentid,double salary){
       
        super(name, age);
        this.enrollmentid=enrollmentid;
        this.salary=salary;
    }
   
   
    @ Override
     void display(){
        System.out.println("teachers");
        System.out.println("name:="+getName());
        System.out.println("age="+getage());
        System.out.println("Salary="+salary);
        System.out.println("employeeid="+enrollmentid);

    }
    @Override
    public void nongrade(){
        System.out.println("teachers dont have grades");

    }
    
}
class student extends person implements graddable{
    private int rollno;
    private int marks;
    student(String name,int rollno,int marks,int age){
        super(name,age);
        this.marks=marks;
        this.rollno=rollno;
    }
    @ Override
    void display(){
        System.out.println("students");
        System.out.println("name="+getName());
            System.out.println("rollno="+getage());
                System.out.println("rollno="+rollno);
                    System.out.println("marks="+marks);

    }
    @Override
    public void grade() {
        System.out.println("students have grades");
        if (marks >= 90)
            System.out.println("Grade : A");
        else if (marks >= 75)
            System.out.println("Grade : B");
        else if (marks >= 60)
            System.out.println("Grade : C");
        else
            System.out.println("Grade : D");

    }
}
    
    

class enrollment{
    private String studentname;private String teachername;
    enrollment(String studentname,String teachername){
        this.studentname=studentname;
        this.teachername=teachername;

    }
 
    void displayenrollments(){
        System.out.println("Enrollment Details");
        System.out.println("studentname"+studentname);
        System.out.println("teachername"+teachername);
       

    }
}
public class Oops14 {
    public static void main(String[] args) {
        student t=new student("vega", 8,12,15);
        t.display();
        t.grade();
        System.out.println();
        Teacher s=new Teacher("altair",22,56,70000);
        s.nongrade();
        s.display();
        System.out.println();
        enrollment en=new enrollment("vega", "altair");
        en.displayenrollments();
        System.out.println("total enrollments="+person.totalcount);
    }
}

 
