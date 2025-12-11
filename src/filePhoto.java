import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class filePhoto {
    public static void main(String[] args)
    {
        String s="C:\\Users\\Amrut\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-12-01 231852.png";
        try (FileOutputStream fis = new FileOutputStream("seven.png"))
            {
            byte[] bytes = s.getBytes();
            fis.write(bytes);
            System.out.println("uploaded the image successfully");
            }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}

