class Cat1
    {
        String name;
        String colour;
        Cat1(String name , String colour )
            {
            this.name = name;
            this.colour = colour;
            }
            public void  Catmethod()
            {
                System.out.println("name is :"+name );
                System.out.println("colour is :"+colour);
            }
    }
    class kitten extends Cat1
    {
       int  age;
       kitten(int age,String name,String colour)
        {
            super(name,colour);
            this.age = age;
        }
        public void  Catmethod()
        {
            System.out.println();
            System.out.println("age is :"+age);
            System.out.println("name is :"+name);
            System.out.println("colour is :"+colour);
        }
    }
public class inheritanceCat {
    public static void main(String[] args) {
        kitten obj = new kitten(2, "sonu", "black");
                obj.Catmethod();
    }
}
