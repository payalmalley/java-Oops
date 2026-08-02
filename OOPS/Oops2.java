package OOPS;
/**
 * student
 */
//problem: Student class=name,marks,age-constructor,getter,display() method...make three objects and display all
 class Student {
String name;
int marks;
int age;
static int count;
 Student(String name, int age,int marks){
    this.name=name;
    this.age=age;
    this.marks=marks;
    count++;
 }

 public int getAge() {

     return age;
 }
 public int getMarks() {
     return marks;
 }
 public String getName() {
   
     return name;
 }
 public void display(){
    System.out.println("name:"+name);
      System.out.println("age:"+age);
        System.out.println("marks:"+marks);
 }
 static void showcount(){
    System.out.println("no. of students="+count);
 }
    
}

public class Oops2 {
    public static void main(String[] args) {
        Student s1=new Student("Altair", 22, 98);
        Student s2=new Student("Vega", 20, 98);
        Student s3=new Student("Altega", 21, 99);

        // s1
System.out.println(s1.getName());
System.out.println(s1.getAge());
System.out.println(s1.getMarks());
//or s1.display();(recommended)

// s2
System.out.println(s2.getName());
System.out.println(s2.getAge());
System.out.println(s2.getMarks());
// s2.display();

// s3
System.out.println(s3.getName());
System.out.println(s3.getAge());
System.out.println(s3.getMarks());
// s3.display();

Student.showcount();

      
    }
}
