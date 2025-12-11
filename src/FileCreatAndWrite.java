import java.io.File;
import java.io.FileWriter;

public class FileCreatAndWrite {
    public static void main(String[] args) {
        File obj  = new File("one.txt");
        try
        {
            if (obj.createNewFile())
            {
                System.out.println("File created");
            }
            else
            {
                System.out.println("File already exists");
            }
            FileWriter fw= new FileWriter(obj,true);
            fw.write("Hello java developers");
            fw.close();
        }
        catch (Exception e)
            {
            System.out.println(e.getMessage());
            }
    }
}
   //oanother samne class, have been is he one  solved

/* reading the file
 we can see in console
  -->> FileInputStream inputStream = new FileInpputStream("ex.txt")

  Using FileReader.read() method
  syntax : FileReader reader = new FileReader("filename.txt")
           int data = reader.read();
  *it is applicable for only to read the small program because of its works based on the line by line and char by char execution

     ***FileInputStream() constructor
     FileInputStream stream = new FileInputStream("filename.txt");
     int byteData = stream.read();



    '*/