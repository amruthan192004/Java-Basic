class person2
{
    String name1;int age1;//attributes
    person2(String name ,int age )//constructor
    {
        name1=name;
        age1=age;
    }
    public void details()// method
    {
        System.out.println(name1+" "+age1);
    }

}

public class constructormethodperson {
    public static void main(String[] args) {
        person2 obj = new person2("Mike",18);//object for constrrctor
        obj.details();//object for method
    }
}
