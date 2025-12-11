class Outer//outer class
{
     private class  Inner // inner class as private
     {
         public void innermethod()
         {
             System.out.println();
             System.out.println("Inside Inner method");
         }
     }
     void detals ()// method inside the outer class ,outer the private class
         {
         Inner n = new Inner();// declared to access the private class
         n.innermethod();
         }
}

public class innerclassPrivate {
    public static void main (String[] args) {
        Outer o = new Outer();
        o.detals();

    }

}
