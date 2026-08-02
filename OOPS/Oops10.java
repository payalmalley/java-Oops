//Interface: Flyable (fly()), Swimmable (swim()), Runnable (run()). Duck — teeno implement kare. Airplane — sirf Flyable. Fish — sirf Swimmable.
package OOPS;

 interface flyable {
void fly();
 }
interface swimmable{
void swim();
}
interface runnable{
    void run();
}
class duck implements flyable,swimmable,runnable{
    public void fly(){

    }
    public void swim(){

    }
    public void run(){

    }

}
class airplane implements flyable{
    public void fly(){}
}
class fish implements swimmable{
    public void swim(){}
}
    

public class Oops10 {
    public static void main(String[] args) {
        duck d=new duck();
        d.fly();
        d.run();
        d.swim();

        airplane a=new airplane();
        a.fly();
        
        fish f=new fish();
        f.swim();

}
    
}
