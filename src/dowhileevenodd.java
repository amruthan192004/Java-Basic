import java.util.Scanner;

public class dowhileevenodd {
    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        System.out.print("Enter a number: ");
        int n=input.nextInt();//2 is even and 3 is odd : the output wii be printed based on even or odd
        do{
            System.out.println(n);
            n+=2;
        }while(n<100);
    }
}
