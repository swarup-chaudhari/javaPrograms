abstract class A {
    String name;
    int id;
    String address;

    A(String name, int id, String address) {
        this.name = name;
        this.id = id;
        this.address = address;
    }

    public void display() {
        System.out.println("Name : " + name);
        System.out.println("id : " + id);
        System.out.println("Address : " + address);
    }

    abstract void show();
}

class B extends A {
    B(String name, int id, String address) {
        super(name, id, address);
    }

    void show() {
        System.out.println("Show Method in Class B ");
    }
}

public class AbstractionEx1 {
    public static void main(String[] args) {
        A a = new B("Swarup", 101, "Pune");
        a.display();
        a.show();

    }
}
