
class multi extends Thread
{
    public  void run()
    {

        System.out.println("Thraed1");
    }
}

class multi2 extends Thread
{
    public  void run()
    {

        System.out.println("Thraed2");
    }
}

public class Multithreading {
    public static void main(String[] args) throws InterruptedException
    {
        Thread t1 = new multi();
        t1.start();
        //System.out.println();
        Thread t2 = new multi2();
        t2.start();
    }
}
