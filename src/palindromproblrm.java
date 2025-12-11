import java.util.Scanner;

public class palindromproblrm {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the Number ");
        int num= sc.nextInt();
        int n=num;
        int rev =0;
        while(num!=0)
        {
            int a= num%10;
            rev=rev*10+a;
            num=num/10;
        }
        if(n==rev)
        {
            System.out.println("Palindrom problrm");
        }
        else
        {
            System.out.println("Not Palindrom problrm");
        }



    }
}
