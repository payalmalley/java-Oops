//E-commerce: abstract Product (price, name), Electronics extends Product, Clothing extends Product. Discountable interface. Cart class jo products store kare.
package OOPS;
abstract class product{
    String name;
    double price;
    product(String name,double price){     
        this.name=name;
        this.price=price;
    }
    
    abstract void display();
}

    interface discountable{
        void discount();
    }
    class electronics extends product implements discountable{
        electronics(String name,double price){
            super( name,price);
            
        }
        @Override
        void display() {
            System.out.println("this is an electronic device");
        }
         public void discount(){
            System.out.println("60% discount");
        }
        
    

    }
    class clothing extends product implements discountable{
        clothing(String name,double price){                                     
        super(name,price);
        
    }
    
         void display(){
            System.out.println("this is a clothing product");

         }
         public void discount(){
            System.out.println("70% discount");

         }
        }
        class cart{
            String productname;
            String brandname;
            double price;
            cart(String productname,String brandname,double price){
                this.productname=productname;
                this.brandname=brandname;
                this.price=price;
            }
        }
    public class Oops13 {
    public static void main(String[] args) {
       
       clothing c=new clothing("maxi", 50000);
       c.display();
       c.discount();
       electronics e=new electronics("straightener", 30000);
       e.display();
       e.discount();
       cart mycart=new cart("straightener", "philips", 60000);
       System.out.println("cart:"+mycart.productname);
       System.out.println("cart:"+mycart.brandname);
       System.out.println("cart:"+mycart.price);
       /*class cart {
    ArrayList<product> products = new ArrayList<>();
    
    void addProduct(product p) {
        products.add(p);
        System.out.println(p.name + " added to cart!");
    }
}

// Main mein:
cart myCart = new cart();
myCart.addProduct(c);
myCart.addProduct(e); */

    }
}
