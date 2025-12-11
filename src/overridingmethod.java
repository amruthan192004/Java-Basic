class mobile1{
    public void m()
    {
        System.out.println("Nokia");
    }
}
class mobile2 extends mobile1
{
    @Override
    public void m()
    {
        System.out.println();
        System.out.println("Samsung");
    }
}

public class overridingmethod {
    public static void main(String[] args) {
        mobile2 obj = new mobile2();
        obj.m();
    }
}
