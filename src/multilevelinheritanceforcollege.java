class college1
{
    String collegename1;
    String address1;
    college1(String collegename,String address )
        {
        this.collegename1=collegename;
        this.address1=address;
        }
        public void collageee()
        {
            System.out.println(collegename1);
            System.out.println(address1);
        }
}
class Department1 extends college1
{
     String depname1;
     Department1(String depname ,String collegename,String address )
      {
         super(collegename,address);
         this.depname1=depname;
        }
        public void depart()
            {
            System.out.println(depname1);
            System.out.println(collegename1);
            System.out.println(address1);
            }

}
class Student1 extends Department1
{
    String stdname1 ;
    int  rollno1;
    Student1(String stdname, int rollno, String collegename, String address , String depname)
        {
            super(collegename , address, depname);
            this.stdname1=stdname;
            this.rollno1=rollno;
        }
        public void student()
        {
            System.out.println("******");
            System.out.println( "Student name:"+stdname1);
            System.out.println("rollnumber :"+rollno1);
            System.out.println("Department name :"+depname1);
            System.out.println("Address :"+address1);
            System.out.println("Depatement ID:"+depname1);
        }
}

public class multilevelinheritanceforcollege {
    public static void main(String[] args) {
        Student1 obj = new Student1("Samarath",23546,"iifa","Bangalore", "Java");
        obj.student();
    }
}
