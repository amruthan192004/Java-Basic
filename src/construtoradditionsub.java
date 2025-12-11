import java.util.Scanner;

class operation{
    public  int sub(int a, int b)
    {
        return a-b;
    }
    public   int sum(int a, int b)
    {
        return a+b;
    }
    public  int multi(int a, int b)
        {
        return a*b;
        }
        public  float div(int a, int b)
        {
        return a/b;
        }
}

public class construtoradditionsub {
    public static void main(String[] args) {
        operation obj = new operation();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the a value ");
        int a = sc.nextInt();
        System.out.println("enter the b value ");
        int b = sc.nextInt();
        int i = obj.sub(a, b);
        System.out.println(i);
        int j = obj.sum(a, b);
        System.out.println(j);
        int k = obj.multi(a, b);
        System.out.println(k);
        float l = obj.div(a, b);
        System.out.println(l);


    }
}
