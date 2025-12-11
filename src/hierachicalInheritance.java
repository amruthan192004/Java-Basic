class one
{
    public void one1()
    {
        System.out.println("one1");
    }
}
class two  extends one
{
    public void two1()
    {
        System.out.println("two1");
    }
}
class three extends one
{
    public void three1()
    {
        System.out.println("three1");
    }
}

public class hierachicalInheritance {
    public static void main(String[] args) {
        two twoobj = new two();
        twoobj.one1();
        twoobj.two1();
        three threeobj = new three();
        threeobj.three1();
    }
}
