
class encap
{
    private String name;
    private int age;
    public String getName()
    {
        return name= "ravi";
    }

    public int getAge()
    {
        return age = 12 ;
    }
}

public class Encapsulation {
    public static void main(String[] args)
    {
        encap obj = new encap();
        System.out.println();
        System.out.println(obj.getName());
        System.out.println(obj.getAge());
    }
}
