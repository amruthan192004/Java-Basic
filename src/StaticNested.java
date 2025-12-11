class outside
{
     static class inside
     {
         void inobject()
         {
             System.out.println();
             System.out.println("inside inside");
         }
     }
}

public class StaticNested {
    public static void main(String[] args) {
        outside.inside obj = new outside.inside();
        obj.inobject();

    }
}
