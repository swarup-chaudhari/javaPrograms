import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {
    public static void main(String[] args) throws IOException {
        try {
            FileWriter writer = new FileWriter("demo.txt");
            writer.write("Hello");
            writer.close();
            System.out.println("File written Successfully");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }

}
