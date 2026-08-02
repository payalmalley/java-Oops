package OOPS;
// Problem:Hospital patient system: private name, private age, private bloodGroup — getters/setterswith
//validation. Age 0- 150ke beech honi chahiye.
class patient_records{
    private String name;
    private int age;
    private String bloodgroup;
    patient_records(String name,int age,String bloodgroup){
        this.name=name;
        this.age=age;
        this.bloodgroup=bloodgroup;
    }
    public void setAge(int age) {
        if (age>0&& age<150) {
           this.age = age;
           System.out.println("valid age:"+age);
        }
        else{
            System.out.println("invalid age");
        }
        
    }
     public void setName(String name){
        this.name=name;
     }
     public void setBlood_group(String blood_group) {
         this.bloodgroup = blood_group;
     }
     public int getAge() {
         return age;
     }
     public String getBlood_group() {
         return bloodgroup;
     }
     public String getName() {
         return name;
     }
    }

public class oops5 {
    public static void main(String[] args) {
        patient_records pr= new patient_records("Vega", 200, "A+");
        System.out.println("name:"+pr.getName());
        System.out.println("age:"+pr.getAge());
        System.out.println("blood group:"+pr.getBlood_group());
        pr.setAge(-9);
        pr.setAge(79);
    }
}
