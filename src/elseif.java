import java.util.Scanner;

public class elseif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int n =  sc.nextInt();

        if(n>0)
        {
            System.out.println(n + " number is +ve ");
        }
        else if(n<0)
        {
            System.out.println(n + " number is -ve ");
        }
        else
        {
            System.out.println(n + " number is zero");
        }
    }
}
