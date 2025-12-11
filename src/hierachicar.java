class car12{
    String fuletype;
    int seats;
    car12(String fuletype, int seats){
        this.fuletype = fuletype;
        this.seats = seats;
    }
    public void car12obj()
    {
        System.out.println("fuletype:"+this.fuletype);
        System.out.println("seats:"+this.seats);
    }
}
class BMW extends car12{
    String colour;
    int price;
    int model;
    BMW(String colour,int price,int model,String fuletype ,int seats)
    {
        super(fuletype,seats);
        this.colour=colour;
        this.price=price;
        this.model=model;
    }
    public void BMWobj()
    {
        System.out.println();
        System.out.println("**BMW**");
        System.out.println("colour:"+this.colour);
        System.out.println("price:"+this.price);
        System.out.println("model:"+this.model);
        System.out.println("fuletype:"+this.fuletype);
        System.out.println("seats:"+this.seats);
    }

}
class  maruthi extends car12{
    String colour;
    int price;
    int model;
    maruthi(String colour,int price,int model,String fuletype ,int seats){
        super(fuletype,seats);
        this.colour=colour;
        this.price=price;
        this.model=model;
    }
    public  void maruthobj()
    {
        System.out.println();
        System.out.println("**maruthi**");
        System.out.println("colour:"+this.colour);
        System.out.println("price:"+this.price);
        System.out.println("model:"+this.model);
        System.out.println("fuletype:"+this.fuletype);
        System.out.println("seats:"+this.seats);
    }
}

public class hierachicar {
    public static void main(String[] args) {
        BMW obj1 =new BMW("white",54637,89,"petrol",8 );
        obj1.BMWobj();
        maruthi obj3 = new maruthi("red",54637,89,"petrol",8 );
        obj3.maruthobj();

    }
}
