public class ArrayLargest {
    public static void main(String[] args) {
        int array[]={4,8,9,6,7,12};
        /*int large=array[0];
        for(int i=0;i<array.length;i++)
        {
            if (array[i] > large)
            {
            large = array[i];

            }
        }
        System.out.println("large is "+large);*/


        int small= array [0];
        for(int j=0;j>array.length;j++){
            if(array[j]<small){
                small=array[j];
            }
        }
        System.out.println(small);
    }
}
