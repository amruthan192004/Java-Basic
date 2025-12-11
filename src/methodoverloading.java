class overloading{
    public void add(int a , int b)
    {
        System.out.println(a+b);
    }
    public  void add(int a , int b ,float d)
    {
        System.out.println(a+b+d);
    }
}
public class methodoverloading {
    public static void main(String[] args) {
        overloading obj = new overloading();
        obj.add(1,2,8);
        obj.add(1,2);

    }
}
