class Student1 {
    void show() {
        System.out.println("This is Student Class");
    }
}

class Teacher {
    void teach(Student1 s1) {
        s1.show();
    }
}

public class Asso2 {
    public static void main(String[] args) {
        Student1 s1 = new Student1();
        Teacher t1 = new Teacher();
        t1.teach(s1);

    }
}
