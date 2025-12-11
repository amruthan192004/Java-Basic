import java.util.Scanner;

public class nestedif {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number");
        int a=sc.nextInt();
        System.out.println("Enter number");
        int b=sc.nextInt();
        System.out.println("Enter number");
        int c=sc.nextInt();
        if(a>b) {
            if (a > c) {
                System.out.println("The a is large");
            } else {
                System.out.println("The b is large");
            }
        }
        else {
            if (b > c)
            {
                System.out.println("The b is large");
            }
            else
            {
                System.out.println("The c is large");
            }

        }
    }
}
