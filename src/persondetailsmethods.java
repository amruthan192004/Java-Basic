import java.util.Scanner;

class person1
{
    public void details (String name , int age)// method declarastion
    {
        System.out.println("Name is "+name);
        System.out.println("Age is "+age);
    }
}
public class persondetailsmethods {
    public static void main(String[] args) {
        person1 obj = new person1();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();
        int age = sc.nextInt();
        obj.details(name,age);
        obj.details(  "ram ",23);

    }
}
