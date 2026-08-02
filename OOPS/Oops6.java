package OOPS;
//Pets → Dog, Cat, Cow — sound() override karo. Array of Pets banao, loop mein sab ka sound() call karo — runtime polymorphism!
class Pets {
    String name;
    Pets(String name){
        this.name=name;
    }
     void sound(){
        System.out.println(name+"Pets makes sound");

    }
}
     class dog extends Pets{
        dog(String name){
            super(name);
        }
    @Override
    void sound(){
        System.out.println(name+"says:woof!!");
    }
}
    class cats extends Pets{
        cats(String name){
         super(name);
        }
        @Override
        void sound(){
            System.out.println(name+" says:Meow!!");
        }
    }
        class cow extends Pets{
            cow(String name){
                  super(name);
            }
            @Override
            void sound(){
                System.out.println(name+ "says:let me check coz idk");
            }
        }
        public class Oops6{

    public static void main(String[] args) {
      Pets[]animals={
        new dog("Tommy"),
        new cats("candy"),
        new cow("maria")
      };
      for(Pets p:animals){
        p.sound();
      }
    }
}
















    


