public class ArrayBasic {
    public  static void main( String[] args)
    {
        int array[] ={ 4,5,2,1,6} ;

       // array [1]=8;//for changing the numbers


       // for (int i =0; i<array.length;i++) //print help of index
        for (int i=array.length-1; i>=0;i--)//reversing the array3
        {
            System.out.println();
            System.out.println(array[i]);
        }

        /*for (int i:array)//use of for loop  and ot use of index
        {
            System.out.println(i);
        }*/

        //System.out.println( array[3] ); //use of direct indexing method

    }
}
