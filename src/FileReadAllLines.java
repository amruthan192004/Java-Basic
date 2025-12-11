
import java.nio.file.Paths;
import java.util.List;
import java .nio.file.Files;


public class FileReadAllLines {
    public static void main(String[] args) {
        try
        {
            List<String> list = Files.readAllLines(Paths.get("one.txt"));//paths is class , path is interface
            for (String s : list)
            {
                System.out.println(s);
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
