import java.util.Scanner;

public class ArraySizeUsingUser {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size =sc.nextInt();
        int[] array =new int[size];// define the array size by user
        System.out.println("Enter the elements of the array");
        for (int i=0;i<array.length;i++)
        {
            array[i] = sc.nextInt();
        }
        System.out.println("array elements are:");
        for (int i=0;i<array.length;i++)
        {
            System.out.println(array[i]);
        }
    }
}
