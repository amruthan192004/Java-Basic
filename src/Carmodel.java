class car
{
    String name = "Maruthi";
    int price = 834532;
    String color = "blue";
    String model = "2025";
    String Regno = "KA2005786";
}
class bike
{
    String name = "splender";
    int price = 123452;
    String color = "black";
}
public class Carmodel {
    public static void main(String[] args)
    {
        car c = new car();
        System.out.println("Name is :"+c.name+"  "+"price is:"+c.price+" "+"color is :"+c.color+" "+"model is :"+c.model+" "+"register number is "+c.Regno+"");
        bike b = new bike();
        System.out.println("Name is :"+b.name+"  "+"price is:"+b.price+" "+"color is :"+b.color+" ");
    }
}
