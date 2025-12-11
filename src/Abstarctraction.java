abstract class join
{
    abstract void sisplay();
}
class join1 extends join
{
    public void  sisplay()
    {
        System.out.println();
        System.out.println("HELLO we are ABSTRACTED");
    }
}

public class Abstarctraction {
    public  static void main(String[] args)
    {
      join1 j = new join1();
      j.sisplay();
    }
}
