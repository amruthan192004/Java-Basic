abstract class joining
{
    abstract void sisplay();
    void java()
    {
        System.out.println("HELLO JAVA DEVELOPOER   ");
    }
}
class joined extends joining
{
    public void  sisplay()
    {
        System.out.println();
        System.out.println("HELLO we are ABSTRACTED");
    }
    public void java()
    {
        System.out.println("HELLO JAVA DEVELOPOER   ");
    }
}


public class abstarctMethodwithNormal {
    public static void main(String[] args)
    {
        joined obj = new joined();
        obj.sisplay();
        obj.java();
    }
}
