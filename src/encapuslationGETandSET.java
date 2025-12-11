class encap1
{
    private String name ="Ajay";
    private int age =30;
    public void  display()
    {
        System.out.println( name +" "+ age);
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setAge(int age)
    {
        this.age = age;
    }
    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }
}

public class encapuslationGETandSET {
    public static void main(String[] args) {
        encap1 obj = new encap1();
        obj.setAge(30);
        obj.setName("Ajay");
        System.out.println(obj.getAge());
        System.out.println(obj.getName());

    }
}
