  abstract class personA
  {
    abstract void display(String name ,int age);
 }
 class personB extends personA
 {
    void display(String name ,int age)
    {
        System.out.println();
        System.out.println( name +" "+ age);
    }
 }
public class abstarctionONPerson {
    public static void main(String[] args)
    {
        personB obj = new personB();
        obj.display("John Smith",30);
    }
}
