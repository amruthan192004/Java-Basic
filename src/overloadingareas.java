class maths {
    public int area(int s)
    {
        return s*s;
    }
    public int  area (int l ,int b)
        {
        return l*b;
        }
        public  float area (float r)
        {
        return 3.14f*r*r;
        }
}
public class overloadingareas {
    public static void main(String[] args) {
        maths obj = new maths();
        System.out.println();
        System.out.println("Area of Square "+ obj.area(3));
        System.out.println("Area of rectangle "+ obj.area(4 ,5));
        System.out.println("Area of circlre  :"+ obj.area(6.87f));
    }
}
