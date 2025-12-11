class outer1
{
    private int age =18;
    public class inner1
    {
        int getvalue()//get method to access private varaible
        {
            return age;
        }
    }
}

public class innerclassOFVariable {
    public static void main(String[] args) {
        //inner1 i = new inner1();
        outer1 n = new outer1();
        outer1.inner1 o = n.new inner1();
        //Outerclassname.Innerclassname Objectname = OuterclassOBJECT .NEW Innerclass name();
        System.out.println(o.getvalue());
    }
}
