public class  Casting{
    public static void main(String[] args) {
        byte b=12;
        int i=b;  // implict type casting (convert small to big)
        double d=12;
        int j =(int)d;  //Explict type casting (convert big to small)
        System.out.println(i);
        System.out.println(j);
    }
}
