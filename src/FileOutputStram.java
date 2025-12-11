import java.io.FileOutputStream;

public class FileOutputStram {
    public static void main(String[] args)
    {
        try (FileOutputStream obj =new FileOutputStream ( " immagine.txt"))
        {
             System.out.println("finally created");
        }
        catch(Exception e)
        {
            System.out.println("Exception occured");
        }
        }
    }

