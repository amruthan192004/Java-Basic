import java.util.Scanner;

class company
{
    public void employe(String name ,double salary,String  role)
    {
        System.out.println(name +" " +salary+" " +role);
    }
    public int department ( int departid , String departmentname)
    {
        System.out.println(departid +" " +departmentname);
        return 0;
    }
}

public class Employmentinmethods {
    public static void main(String[] args) {
        company obj = new company();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name ");
        String name = sc.nextLine();
       System.out.println("Enter the role ");
        String role = sc.nextLine();
       System.out.println("Enter the salary");
        double salary = sc.nextDouble();
        sc.nextLine();
         obj.employe(name ,salary , role);



        System.out.println("Enter the department id ");
        int departid = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the department name");
        String departmentname = sc.nextLine();
         obj.department(departid, departmentname);



    }
}
