import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileReaderDemo2 {
    public static void main(String[] args) throws IOException {
        try {
            File file = new File("demo.txt");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
        } catch (IOException e) {
            System.out.println(e.getLocalizedMessage());

        }
    }
}
