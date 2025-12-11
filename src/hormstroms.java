import java.util.Scanner;

public class hormstroms {//power of the number returs the same number

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int number = sc.nextInt();
        int n = number;
        int r = 0;
        while (number != 0) {
            int a = number % 10;
            r = r + a * a * a * a;
            number = number / 10;
        }
        if (r == n) {
            System.out.println("aramstorm number");
        } else {
            System.out.println(" it is  not a aramstorm number");

        }
    }
}