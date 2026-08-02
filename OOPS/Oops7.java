//Vehicle → Car, Bike, Truck — fuel() override karo. super keyword se Vehicle ka display() bhi call karo.
package OOPS;
class vehicle{
    String vehiclename;
    vehicle(String vehiclename){
    this.vehiclename=vehiclename;
}
void display(){
    System.out.println(vehiclename);
}
    void fuel(){
        System.out.println(vehiclename+"needs fuel");
    }
}
    class car extends vehicle{
        car(String vehiclename){
            super(vehiclename);
        }
    @Override
    void fuel(){
        System.out.println(vehiclename+"needs fuel");
    }
    @Override
    void display(){
        super.display();
        System.out.println("this is car");
    }

    }
class bike extends vehicle{
        bike(String vehiclename){
            super(vehiclename);
        }
    @Override
    void fuel(){
        System.out.println(vehiclename+"needs fuel");
    }
    @Override
    void display(){
        super.display();
        System.out.println("this is bike");
    }
    }

class truck extends vehicle{
        truck(String vehiclename){
            super(vehiclename);
        }
    @Override
    void fuel(){
        System.out.println(vehiclename+"needs fuel");
    }
    @Override
    void display(){
        super.display();
        System.out.println("this is truck");
    }


    }

public class Oops7 {
    public static void main(String[] args) {
        vehicle[]viii={
            new car("bmw"),
            new bike("hero"),
            new truck("melody")};
            for (vehicle v:viii){
                v.display();
                v.fuel();
                System.out.println();
              

            }
        
    }
}
