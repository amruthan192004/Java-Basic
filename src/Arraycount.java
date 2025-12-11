import java.util.Scanner;

public class Arraycount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array");
        int size = sc.nextInt();
        int[]array=new int[size];
        System.out.println("Enter the elements of an array");
        for(int i=0;i<size;i++)
        {
            array[i] = sc.nextInt();
        }
        System.out.println("enter the array element ");
        int element =sc.nextInt();
        int count=0;
        for (int i =0;i<size;i++)
        {
            if(array[i] ==element)
                {
                count++;
                }
        }
       System.out.println(element +"is repeated  "  + count + "  times");

    }
}
// to count the number that are repated
/*for (int i =array.length-1;i>=0;i--)
{
System.out.println(array[i]);
}
 */
