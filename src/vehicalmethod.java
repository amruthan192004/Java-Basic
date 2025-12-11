class vechical
{
    String name1;
    int regno1;
    int price1;
    vechical (String name,int regno,int price)
    {
        name1=name;
        regno1=regno;
        price1=price;
    }
    public void vdetails(String colour)
        {
        System.out.println("Name :"+name1);
        System.out.println("Reg no :"+regno1);
        System.out.println("Price :"+price1);
        System.out.println("colour :"+colour );
        }
}
public class vehicalmethod {
    public static void main(String[] args) {
        vechical obj =new vechical( "bike " , 5463, 897);
        obj.vdetails("blue" );
    }
}
