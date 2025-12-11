import java.io.File;

public class FileException
{
public static void main(String[] args)
    {
        File obj = new File("one.txt");
        try
        {
            if (obj.createNewFile())
            {
                System.out.println();
                System.out.println("File created successfully");
            }
            else
            {
                System.out.println();
                System.out.println("File already exists");
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

    }
}
/* File is a inbuilt calsss.
Syntax ; to create a file .
        File  filename  =new file ("creatingthe file " )
        file.createNewFile():   to reate a object for a file

      --  using FileOutputStream() construct
           Syn: FileOutputStream fos = new FileOutputStram ()




              */