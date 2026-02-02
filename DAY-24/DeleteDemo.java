import java.io.File;
public class DeleteDemo {
    public static void main(String[] args) {
        File file = new File("demo.txt");
        if (file.delete()) {
            System.out.print("File Deleted");

        } else {
            System.out.println("File not found");
        }

    }
}
