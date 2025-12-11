interface  classs
{
        void adddd ( int c, int d);
}
interface classs2
{
        void subbb(int a, int b);
}

class object12 implements classs2 ,classs
    {
        public void adddd( int c, int d)
        {
            System.out.println();
            System.out.println(c+d);
        }
        public void subbb (int a, int b)
            {
            System.out.println(a-b);
            }
    }

public class abstractioninmmethods {
    public static void main(String[] args) {
        object12 a = new object12();
        a.adddd(6,9);
        a.subbb(9,3);
    }
}
