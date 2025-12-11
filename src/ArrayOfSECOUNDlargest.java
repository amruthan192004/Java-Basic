import java.util.Scanner;

public class ArrayOfSECOUNDlargest {
    public  static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();
        System.out.println("Enter the elements in the array:");
        int[] arr = new int[n];
        for (int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }

        int large1 = 0;
        int large2 = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > large1) {
                large2 = large1;
                large1 = arr[i];
            } else if (arr[i] > large2 && arr[i] != large1) {
                large2 = arr[i];
            }
        }
        System.out.println("The  Secound largest element in the array is:"+large2);
    }
}
