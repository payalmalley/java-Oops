//Multi-level: Animal → Mammal → Dog. Har level pe ek method add karo. Dog ke object se sab methods call karo.
package OOPS;
class Animal{
    String name;
     Animal(String name){
        this.name=name;
    }
        void eat(){
            System.out.println(name+"eats");
        }

    }
    class mammal extends Animal{
      mammal(String name){
        super(name); 
}
    void eats(){
        System.out.println("mammal eats food");
    }
    }
    class dogs extends mammal{
        dogs(String name){
        super(name);
    }
    
    void run(){
        System.out.println("they run");
    }
}

public class Oops8 {
    public static void main(String[] args) {
        Animal[]ani={
            new Animal("ani"),
            new mammal("poooo"),
            new dogs("goooo")};
           /*   dogs d=new dogs("poooo");
             d.run();
             d.eat();
             d.eats();*/
             for(Animal a:ani){
                a.eat();
             }

        
        
    }
}
