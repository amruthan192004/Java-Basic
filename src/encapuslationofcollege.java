class myself
{
    String name;
    String address;
    String clgname;
    int age;
    public void  setName(String name)
    {
        this.name=name;
    }
    public void setAddress(String address)
    {
        this.address=address;
    }
    public void setClagname(String clgname)
    {
        this.clgname=clgname;
    }
    public void setAge(int age)
    {
        this.age=age;
    }
    public String getName()
    {
        return name;
    }
    public String getAddress()
    {
        return address;

    }
    public String getClagname()
    {
        return clgname;
    }
    public int getAge()
    {
        return age;
    }
}

public class encapuslationofcollege {
    public static void main(String[] args) {
        myself obj=new myself();
        obj.setName("Ajay");
        obj.setAddress("Brown");
        obj.setClagname("Sparrow");
        obj.setAge(12);
        System.out.println(obj.getName());
        System.out.println(obj.getAddress());
        System.out.println(obj.getClagname());
    }
}
