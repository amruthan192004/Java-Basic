abstract class AB{
    String name ;
    int age;
    AB(String name,int age)
    {
        this.name=name;
        this.age=age;
    }
    abstract  void display();
}
class AC extends AB{
    AC(String name,int age)
        {
        super(name,age);
        }
        void display()
        {
            System.out.println();
            System.out.println( name +" "+ age);
        }
}
public class abstarctmethod {
    public static void main(String args[])
    {
        AC obj = new AC ("Amrutha ",92);
        obj .display();

    }
}
