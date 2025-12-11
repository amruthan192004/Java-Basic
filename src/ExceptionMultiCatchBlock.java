public class ExceptionMultiCatchBlock {
    public static void main(String[] args)
    {

        int array[]={1,2,3};
        int a=array[1]/0;

        try
        {
            System.out.println(a);
        }
        catch(ArithmeticException e)
            {
                System.out.println();
            System.out.println("Arithmetic Exception");
            }
        try
        {
            int array2[] ={1,2,3};

            System.out.println(array2[5]);
        }
        catch(ArrayIndexOutOfBoundsException e)
            {
                System.out.println();
                System.out.println(array[5]);
                System.out.println("Array Index Out Of Bounds");

            }

    }
}
