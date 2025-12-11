class Dog {
   String name = "Munna";
   int age = 20;
   String color = "Black";
}
class Cat  {
    String name = "sunna";
    int age = 3;
    String color = "white";
}
public class object {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        //we can create multiple object for same class
        System.out.println("Name is :"+d.name+"  "+"age is:"+d.age+" "+"colour is :"+d.color+" ");
        System.out.println("Name is :"+c.name+"  "+ "Age is :"+c.age +" " +"color is :"+c.color+" ");
    }
}