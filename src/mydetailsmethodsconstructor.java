
class detailsmethods
{
    String name1;
    int age1;
    String address1;
    detailsmethods(String name, int age, String address)
    {
        name1 = name;
        age1 = age;
        address1 = address;
    }
    public void display(){
        System.out.println();
        System.out.println("Name :"+name1);
        System.out.println("Age :"+age1);
        System.out.println("Adress:" +address1);
    }
}

public class mydetailsmethodsconstructor {
    public static void main(String[] args) {
        detailsmethods d = new detailsmethods("Amrutha.n",21,"bangalore" );
        d.display();
    }

}
