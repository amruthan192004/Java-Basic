public class reverseofmiorrortriangle {
    public static void main(String[] args) {
        int n=5;
        for(int i=5; i>=n; i--)
        {
            for(int j=n;j>i;j--)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++)
            {
                if(i==n || k==i ||k==1)
                System.out.print("*"+" ");
                else
                System.out.print(""+k+" ");
            }
            System.out.println();
        }
}
    }
