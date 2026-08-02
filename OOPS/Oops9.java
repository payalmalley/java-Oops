//Abstract Shape — abstract area() aur perimeter(). Circle, Rectangle, Triangle implement karo. Display() concrete method abstract class mein rakho
package OOPS;

abstract class shape{
    String color;
     double area;
     double perimeter;
      shape(String color){
        this.color=color;
        
     }
     abstract double area();
     abstract double perimeter();
void display(){
    System.out.println("color is:"+color);
    System.out.println("area:"+area);
    System.out.println("perimeter is:"+perimeter);
}
}
class circle extends shape{ 
    double radius;
    circle(String color,double radius) {                             
          super(color);
          this.radius=radius;
      }  
      @Override
          double area(){return 3.14*radius*radius;}
          @Override
          double perimeter(){return 2*3.14*radius;}
             }
    class rectangle extends shape{
        double length,width;
        rectangle(double length,double width,String color){
           super(color);
           this.length=length;
           this.width=width;
        }
    
            @Override
          double area(){return length*width;}
          @Override
          double perimeter(){return 2*(length+width);}
        }
    
    class triangle extends shape{
        double len;double w;double h;
        triangle(double len,double w,double h,String color){ 
            super(color);
            this.len=len;
            this.w=w;
            this.h=h;
    }
            @Override
          double area(){return 1/2*w*h;}
          @Override
          double perimeter(){return len+w+h;}
   
    }

public class Oops9 {
    public static void main(String[] args) {
        shape s1=new circle("red",34);
        s1.display();

        shape s2= new rectangle(45,78,"blue");
        s2.display();

        shape s3= new triangle(56,98,67,"green");
        s3.display();
    }
}
