abstract class demooo
{
    abstract void add(int a,int b);
}

public class Anonymousclass {
    public static void main(String[] args) {
        demooo a = new demooo()
        {
            public void add(int a , int b)
            {
                System.out.println("***");
                System.out.println(a+b);
            }
        };
        a.add(1,2);
    }
}
