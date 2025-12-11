class one2 implements Runnable
{
    public void run() // multi threading  using Runnable interface
    {
        for(int i=0;i<4;i++)
        {
            System.out.println("Java developers");
            try {
                Thread.sleep(2000);}
            catch (Exception e) {
                System.out.println(e);}
        }
    }
}
class two2 implements Runnable
{
    public void run()
    {
        for(int i=0;i<4;i++)
        {
            System.out.println("React  developers");
            try {
                Thread.sleep(3000);}
            catch (Exception e) {
                System.out.println(e);}
        }
    }
}


public class MultiThreadusingInterface {
    public static void main(String[] args)
    {
      /* one2 obj1 = new one2();
        two2 obj2 = new two2();  //sir implementation

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();*/
        Thread t1 = new Thread(new one2());
        Thread t2 = new Thread(new two2());
        t1.start();
        t2.start();

    }
}
