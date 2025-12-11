 class  A1
 {
     public void demo1()
     {
         System.out.println("Hello Parents");
     }
 }
 class B2 extends A1
 {
     public void demo2()
     {
         System.out.println("Hello chid and Parents");
     }
 }

public class inheritance {
    public static void main(String[] args) {
        B2 obj = new B2();
        obj.demo1();
        obj.demo2() ;
    }
}
