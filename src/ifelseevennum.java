import java.util.Scanner;

public class ifelseevennum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a value ");
        int num = sc.nextInt();
        if (num%2 ==0)
        {
            System.out.println("you are even");
        }
        else {
            System.out.println("you are odd");
        }
    }
}
