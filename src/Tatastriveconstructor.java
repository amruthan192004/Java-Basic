class Tatastrive
{
    String coursename1;
    int batchname1;
    int duration1;
    Tatastrive(String coursename, int batchname, int duration)
        {
        coursename1 = coursename;
        batchname1 = batchname;
        duration1 = duration;
        }
        public void extra(String adress , int mobilenum){
        System.out.println("Course Name :"+coursename1);
        System.out.println("Batch Name :"+batchname1);
        System.out.println("Duration :"+duration1);
        System.out.println("adress :"+adress  );
        System.out.println("mobilenum :"+mobilenum);
        }
}
public class Tatastriveconstructor {
    public static void main(String[] args) {
        Tatastrive t1 = new Tatastrive( "Aws", 0001, 4);
        t1.extra("bangalore",98867543);
         System.out.println();
        Tatastrive t2 = new Tatastrive( "Cyber security", 0002, 3);
        t2.extra("Bangalore",872209736);
        System.out.println();
        Tatastrive t3 = new Tatastrive( "Java full Stack", 0003, 4);
        t3.extra("Nagavara",988629736);
    }
}
