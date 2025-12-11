class  java1
{
    public  void greet()
    {
        System.out.println("Hello Developer");
    }
    public int add(int a, int b)
        {
          return a+b;
        }
        public  int  sub(int a, int b)
        {
            return a-b;
        }
}
public class multiplemethodssameclas {
    public static void main(String[] args) {
        java1 obj1=new java1();
        obj1.greet();
        int r=obj1.add(1,2);
        System.out.println(r);
        int y=obj1.sub(3,4);
        System.out.println(y);
    }
}
