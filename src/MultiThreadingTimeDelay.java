class one1 extends Thread
{
    public void run() // multi threading  useing inbuilt class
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
class two1 extends Thread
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

public class MultiThreadingTimeDelay {
    public static void main(String[] args)
    {
        one1 obj1 = new one1();
        two1 obj2 = new two1();
        obj1.start();
        obj2.start();

    }

}
