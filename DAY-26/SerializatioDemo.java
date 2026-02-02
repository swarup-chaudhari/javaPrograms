import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable {
    String name;
    int id;

    Student(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

public class SerializatioDemo {
    public static void main(String[] args) {
        try {
            Student s1 = new Student("Swarup", 23);

            FileOutputStream fos = new FileOutputStream("student.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(s1);
            oos.close();
            fos.close();

            System.out.println("Object Serialized Successfully");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
