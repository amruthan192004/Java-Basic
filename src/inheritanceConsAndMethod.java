class Dog1
{
    String colour;
    Dog1(String colour)//constructor
    {
        this.colour=colour;
    }
    public void ddetails() //method
        {
        System.out.println( colour);
        }
}
class BabyDog extends Dog1
{
    String name;
    BabyDog(String name,String color )//constructor
    {
        super(color);
        this.name=name;
    }
    public void bdetails() //method
    {
        System.out.println("name is :" + name );
        System.out.println( "Colour is :" + colour);
    }
}


public class inheritanceConsAndMethod {
    public static void main(String[] args)
    {
        BabyDog obj = new BabyDog(" Barbi","white");
        obj.bdetails();
    }
}
