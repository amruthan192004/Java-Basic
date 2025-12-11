public class ArrayMultiDimensional {
    public static void main(String[] args){
        int array1 [][] = {
                {2,3,5},
                {6,6,5}, //i = r0ws
                {3,7,6}  //j = coloum
        };
        for (int i=0;i< array1.length;i++)
        {
            for(int j=0;j<3;j++)
                {
                System.out.print(array1[i][j]+" ");
                }
            System.out.println();
        }
    }
}
