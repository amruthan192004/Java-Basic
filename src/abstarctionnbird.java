

abstract class birds
{
    String name;
    String colour;
    birds(String name,String colour)
    {
        this.name=name;
        this.colour=colour;
    }
    abstract void bird2(String name ,String colour,String age );
}
class Dogs extends birds
{
    Dogs(String name,String colour)
    {
        super(name,colour);
        System.out.println();
        System.out.println( name +" "+ colour);
    }
        void  bird2(String name ,String colour,String age )
        {
            System.out.println(name+" "+colour+" "+age);
        }
   public void dogs(String name ,String colour,String breed)
    {
        System.out.println(name+" "+colour+" "+breed);
    }

}

public class abstarctionnbird
{
    public static void main(String args[])
    {
       Dogs obj = new Dogs("Sparrow","Brown");
       obj.bird2("Sparrow","Brown","12");
       obj.dogs("cuty","white","Hybird");
    }
}
