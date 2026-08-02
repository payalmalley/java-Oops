package OOPS;
/**
 * Employee
 */
//Employee class: private salary, private name — setter mein validate karosalary 0se zyada ho. Getter se
//accesskaro.
 class Employee {
private double salary;
private String name;
Employee(double salary, String name){
    this.salary=salary;
    this.name=name;
}
public void setName(String name) {
    this.name = name;
}
public void setSalary(double salary) {
    if (salary>0) {
    this.salary = salary;   
}
else{
    System.out.println("invalid");
}

}
public String getName() {
    return name;
}
public double getSalary() {
    System.out.println("Salary:"+salary);
    return salary;
}

}
public class oops4 {
    public static void main(String[] args) {
        Employee em=new Employee(700000, "Vega");
        System.out.println("Salary:"+em.getSalary());
         System.out.println("name:"+em.getName());
         em.setSalary(50000);
         em.setSalary(-569985785);

    }
}
