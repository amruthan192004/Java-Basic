interface bird
  {
    void bird(String colour, int age);
  }
interface sparrow extends bird
  {
    void sparrow(String colour);
   }
interface parrot extends sparrow
   {
    void parrot(String colour);
   }

class nests implements bird,sparrow,parrot {
    @Override
    public void bird(String colour, int age) {
        System.out.println();
        System.out.println("bird colour"+"-> "  +colour);
        System.out.println("bird age"+"->  "+age);
    }
    @Override
    public void sparrow(String colour) {
        System.out.println();
        System.out.println("sparrow colour"+" -> "+colour);
    }
    @Override
    public void parrot(String colour) {
        System.out.println("parrot colour"+"-> "+colour);
    }
}
public class hierachicalbird {
    public static void main(String[] args) {
        nests obj = new nests();
        obj.bird("pink",1);
        obj.sparrow("blue");
        obj.parrot("green");
    }
}
