class parentmobile
{
    public int Mobile ( String name,String model,String colour ,int price,int rom)
    {
        System.out.println(" Mobile name ;"+name);
        System.out.println(" Mobile model ;"+model);
        System.out.println(" Mobile colour ;"+colour);
        System.out.println(" Mobile price ;"+price);
        System.out.println(" Mobile rom ;"+rom);
        return 0;
    }
}
class childmobile extends parentmobile
{
    public  int Mobile ( String name,String model,int rom)
    {

        System.out.println();
        System.out.println("**PHONE**");
        System.out.println(" Mobile name :"+name);
        System.out.println(" Mobile model :"+model);
        //System.out.println(" Mobile colour :"+colour);
        //System.out.println(" Mobile price :"+price);
        System.out.println(" Mobile rom :"+rom);
        return 0;
    }
    public  int Laptop ( String name,String model,String colour,int price,int rom)
    {
        System.out.println();
        System.out.println("**LAPTOP**");
        System.out.println(" Laptop name :"+name);
        System.out.println(" Laptop model :"+model);
        System.out.println(" Laptop colour :"+colour);
        System.out.println(" Laptop price :"+price);
        System.out.println(" Laptop rom :"+rom);
        return 0;
    }
}
public class overridingformobileofParents {
    public static void main(String[] args) {

        childmobile obj1 = new childmobile();
        obj1.Mobile("Samsung ","CPGH6789","WHITE",12000, 12);
        obj1.Laptop("HP","inel core 12","gray",45000,12);
    }
}
