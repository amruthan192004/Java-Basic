 class interest
 {
    public float simple( int p ,float r)
    {
        return p*r/100;
    }
    public float simple(int p,int r,float t)
    {
        return p*r*t/100;
    }
 }

public class newoverloading {
    public static void main(String[] args) {
        interest obj = new interest();
        System.out.println();
        System.out.println("interest : " +obj.simple(10,20));
        System.out.println("Interst with time "+obj.simple(10,20,6));
    }
}
