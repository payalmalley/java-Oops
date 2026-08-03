//Library Management System: abstract Book class, FictionBook aur TextBook extend kare. Borrowable interface implement kare. LibraryMember class banao jo books borrow kar sake.
package OOPS;
 abstract class book{
    String color;
    int pages;
    book(String color,int pages){
        this.color=color;
        this.pages=pages;

    }
    abstract void display();
}
interface borrowable{
    void borrow();
    
}
    class fictionbook extends book implements borrowable{
         fictionbook(String color,int pages){
             super( color,pages) ;
         }
             public void borrow(){
                System.out.println("this book can be borrowed");

             }
             void display(){}
    }
    class textbook extends book implements borrowable{
        textbook(String color,int pages){
             super(color,pages);

        }
        public void borrow(){
            System.out.println("this book is borrowable");
        }
        void display(){}
       
    }
    class librarymember{
        String studentname="name";
        int age;
        librarymember(String studentname,int age){
            this.studentname=studentname;
            this.age=age;
        }
        
    }
public class Oops12 {
    public static void main(String[] args) {
        fictionbook fc=new fictionbook("yellow", 60);
        fc.borrow();
        textbook tx=new textbook("red", 80);
        tx.borrow();
        librarymember lm=new librarymember("vega", 20);
        System.out.println(lm.studentname+"borrowed a book");

    }
}
