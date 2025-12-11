import java.util.Scanner;

public class ArrayMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rows and colums of 1st array");
        int r1 = sc.nextInt(); // to store rows of 1st array
        int c1 = sc.nextInt(); //          colums   1st

        System.out.println("Enter the rows and columns of 2nd  array");
        int r2 = sc.nextInt();  // to store rows of 2nd array
        int c2 = sc.nextInt();  //            colums  2nd

        int[][] a = new int[r1][c1]; // empty array of 1st , 2nd , 3rd
        int[][] b = new int[r2][c2];
        int[][] c = new int[r2][c2];

        System.out.println("Enter the elements of 1st array");
        for (int i=0;i<r1;i++)    //
        {
            for(int j=0;j<c1;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println();

        System.out.println("Enter the elements of 2nd array");
        for (int i=0;i<r2;i++)
        {
            for(int j=0;j<c2;j++)
            {
                b[i][j]=sc.nextInt();
            }
        }
        System.out.println();

        System.out.println(" of both the array");
        for (int i=0;i<r1;i++) {
            for (int j = 0; j < c2; j++) {//for Multiplication the other variable is used
                c[i][j] = 0;
                for (int k = 0; k < r2; k++) {
                    c[i][j] = a[i][k] * b[k][j]; //logic for multiplication
                }
            }
        }

        for (int i=0;i<r2;i++)
        {                               // for displaying  the output
            for(int j=0;j<c2;j++)
            {
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }

    }
}
