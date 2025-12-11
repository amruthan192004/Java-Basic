import java.io.File;

public class FilesDeleting
{
    public static void main(String[] args)
    {
        File obj = new File("six.jpj");
        if (obj.exists())
        {
            if (obj.delete())
            {
                System.out.println("File deleted successfully");
            }
            else
            {
                //System.out.println();
                System.out.println("File not deleted successfully");
            }
        }
        else
        {
            System.out.println("File does not exist");
        }
    }
}
