import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

class User1 implements Serializable {
    String name;
    int id;

}

public class DeserializationDemo {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

        User1 u1 = new User1();
        u1.name = "Swarup";
        u1.id = 123;

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("user1.ser"));
        User u2 = (User) ois.readObject();
        ois.close();

        System.out.println(u2.name);
        System.out.println(u2.id);

    }
}
