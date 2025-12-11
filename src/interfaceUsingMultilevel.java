interface grandparents
{
   public void summ(int a, int b);
}
interface  parents extends  grandparents
{
    public void multi(int c, int d);
}
class child implements grandparents ,parents
{
    public void summ(int a, int b)
    {
        System.out.println();
        System.out.println(a+b);
    }

    public void multi(int c, int d)
    {
        System.out.println();
        System.out.println(c*d);
    }
}

public class interfaceUsingMultilevel {
    public static void main(String[] args) {
        child c = new child();
        c.summ(3,4);
        c.multi(5,6);
    }

}
