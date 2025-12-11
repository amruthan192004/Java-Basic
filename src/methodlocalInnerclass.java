class namee//outer class
{
    void  outmethod () //method
    {
         class nameinner//class inside the method
         {
             void innmethod()
             {
                 System.out.println();
                 System.out.println("Inside the method");
             }
         }
         nameinner ni = new nameinner();
         ni.innmethod();
    }
}

public class methodlocalInnerclass {
    public static void main(String[] args)
    {
        namee n = new namee();
        n.outmethod();
    }
}
