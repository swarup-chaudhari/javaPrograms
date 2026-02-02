import java.io.File;
import java.io.IOException;

public class ExceptionHandlingDemo {
    public static void main(String[] args) {

        try {
            File file = new File("demo.txt");
            if (file.createNewFile()) {
                System.out.println(file.getName());

            } else {
                System.out.println("File Already Exist");
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}