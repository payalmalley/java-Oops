//Abstract class vs Interface demo: Animal abstract class banao (common properties), Trainable interface banao (train() method). Dog extends Animal implements Trainable.
package OOPS;
abstract class animal{
    String name="tommy";
    int age=6;
    animal(String name,int age){
        this.name=name;
        this.age =age;

    }
    void run(){
        System.out.println("they run");
    }
    void eat(){
        System.out.println("they eat");
    }
    void makesound(){
        System.out.println("they makes sound");
    }
    
}
 interface trainnable {
    void train();
    

    
}
class dog extends animal implements trainnable{
    dog(String name,int age){
        super(name,age);

    }
    public void train(){
        System.out.println("dog is trained now");
    }


    

}
public class Oops11 {
    public static void main(String[] args) {
        animal a=new dog("tommy",7);
        a.eat();
        a.run();
        a.makesound();
        dog d=new dog("tommy,", 7);
        d.train();
    }
}
