import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the array elements:");
        int size=sc.nextInt(); //size of array
        int [] array=new int[size];//initilize the empty array storage
        System.out.println("enter the elements of the array elements:");
        for (int i=0;i<array.length;i++)
        {
            array[i] = sc.nextInt();

        }
        System.out.println("sum of array element :");
        int sum=0;
        for (int i=0;i<array.length;i++)
        {
            sum+=array[i];//sum=sum+array[i];
        }
        System.out.println(sum);
        int avg=sum/array.length;

        System.out.println("average of array element : "+avg );
    }
}
