 interface A31
 {
     default int demo7(int a , int b)//default method
         {
         return a + b;
         }
         static void demo7()
     {
         System.out.println("demo7");
     }
 }
 class A32 implements A31// default method access through class
 {

 }

public class interfaceDefault implements A31
{
        public static void main(String[] args) {
            A32 a = new A32();
            System.out.println();
            System.out.println(a.demo7(1,2));
            A31.demo7();
            //static can call through interface name
        }
}
