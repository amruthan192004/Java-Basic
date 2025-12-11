public class reverseequaliteral {
        public static void main(String[] args) {
            for(int i=5;i>=1;i--)//initialing the  rows
            {
                for(int j=5;j>i;j--)// to initialize the space
                {
                    System.out.print(" ");
                }
                for(int k=1;k<=2*i-1;k++)  //to initialize the Star
                {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }


