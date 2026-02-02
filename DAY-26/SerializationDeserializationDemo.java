import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class User implements Serializable {
    String name;
    int id;
}

public class SerializationDeserializationDemo {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

        User u = new User();
        u.name = "Swarup";
        u.id = 45;

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("user.ser"));
        oos.writeObject(u);
        oos.close();

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("user.ser"));
        User u1 = (User) ois.readObject();
        ois.close();

        System.out.println(u1.name);
        System.out.println(u1.id);

    }
}