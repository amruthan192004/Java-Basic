class A
{
    A(){
        System.out.println("hello");
    }
    A(int a){
        System.out.println(a);
    }
    A(int a,int b){
        System.out.println(a);
        System.out.println(b);
    }
}

public class constructorwithdifferentconst {
    public static void main (String args[] ) {
        A obj = new A();
        A obj1 = new A(7);
        A obj2 = new A(99,8);
    }
}
