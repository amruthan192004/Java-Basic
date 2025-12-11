interface keerthi
{
    static String place  = "Bangalore";
    final int month= 9 ;
}
interface ramya  extends keerthi
    {
        static void ramya12(String name)
        {
            System.out.println(name);
        }
    }
    interface Teju extends ramya
    {
        static void Teju12(String address)
        {
            System.out.println(address);
        }
}
class girls implements ramya, Teju, keerthi
{
    public void girlspg(String myaddress)
    {
        System.out.println(myaddress);
    }
}

public class interfaceHierachal {
    public static void main(String[] args)
    {
        girls g = new girls();
        System.out.println(g.place);
        System.out.println(g.month);
        ramya.ramya12("Ramya shaker");
        Teju.Teju12("Bangalore");

    }
}
