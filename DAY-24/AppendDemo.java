import java.io.FileWriter;
import java.io.IOException;

public class AppendDemo {
    public static void main(String[] args) throws IOException {
        try {
            FileWriter writer = new FileWriter("demo.txt",true);
            writer.write(" Good Morning");
            writer.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
