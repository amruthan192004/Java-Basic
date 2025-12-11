class employe{
    String emp_name ="Amrutha.N";
    String emp_id = "Emp12345";
    String emp_salary = "7.89LPA";
}
class Department{
    String Dep_id ="01";
    String Dep_name ="Developer";
}

public class employee
{
    public static void main(String[] args)
    {
        employe e =new employe ();
        System.out.println("Name is :"+e.emp_name+" ");
        System.out.println(" ID is :"+e.emp_id+" ");
        System.out.println("Salary is :"+e.emp_salary+" ");
        Department  d = new Department();
        System.out.println("Department name is :"+d.Dep_name+" ");
        System.out.println("Department ID is :"+d.Dep_id+" ");

    }

}
