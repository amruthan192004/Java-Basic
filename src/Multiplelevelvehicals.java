 class  vehicle1
 {
    String colour;
    vehicle1(String colour)
        {
        this.colour=colour;
        }
        public void vehicledetail()
         {
             System.out.println(colour);
         }
 }
 class car1 extends vehicle1
 {
     int regno;
     double price;
     car1(String colour,int regno,double price)
     {
         super(colour);
         this.regno=regno;
         this.price=price;
     }
     public void cardetails()
     {
         System.out.println(colour);
         System.out.println(regno);
         System.out.println(price);

     }
 }
class  Bike1 extends car1
{
    String name;
    Bike1(String name,String colour,int regno,double price)
    {
        super(colour ,regno, price);
        this.name=name;
    }
    public void bdetails()
        {
        System.out.println(colour);
        System.out.println(regno);
        System.out.println(price);
        System.out.println(name);
        }
}

public class Multiplelevelvehicals {
    public static void main(String[] args)
    {
         Bike1 obj =new Bike1 ("maruthi","Black",123213,400000 );
                obj. bdetails();
    }
}
