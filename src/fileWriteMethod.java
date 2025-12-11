import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

public class fileWriteMethod {
    public static void main(String[] args) {
        String s = "five.txt";
        try {
            Files.write(Paths.get(s), "hello develpers".getBytes());
            System.out.println("File written successfully");
        }
        catch ( Exception e)
            {
            System.out.println("Exception occured");
            }
    }
    }

