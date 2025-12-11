class Bank
{
    public int HDFC(String name ,String Address)
    {
        System.out.println(" name:"+name);
        System.out.println("Address:"+Address);
        return 0;
    }
    public int HDFC(String name ,int accno ,String IFSCcode)
    {
        System.out.println("name:"+name);
        System.out.println("Account number:"+accno);
        System.out.println("IFSCcode:"+IFSCcode);
        return 0;
    }
}
public class overloadingOfBank {
    public static void main(String[] args) {
        Bank obj = new Bank();
        System.out.println();
        //System.out.println("Account Details at Bangalore  :"+obj.HDFC("Amrutha","Bangalore"));
        System.out.println(obj.HDFC("nethu",2341567,"ASDR450099"));
    }
}
