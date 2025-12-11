import java.util.Scanner;

public class Operators {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in); //  used to implemet when user defined
            System.out.println("enter a  value ");
            int a=sc.nextInt();
            System.out.println("enter b value");
            int b=sc.nextInt();

            System.out.println("addition "+ (a+b));
            System.out.println("multiplication "+ (a*b));
            System.out.println(a/b);
            System.out.println(a%b);
            System.out.println(--a);
            System.out.println(a++);
            System.out.println(a-b);

        }
}
