
interface  A11
{
    void gret();
}
class B11 implements A11
{
    public  void gret()
    {
        System.out.println();
        System.out.println("Interface in Java");
    }
}
public class absterface {
    public static void main(String[] args) {
        A11 obj = new B11();
        obj.gret();
    }
}
