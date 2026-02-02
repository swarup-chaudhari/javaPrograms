class Example {
    public void display() {
        System.out.println("You are in Example class");
    }
}

public class Demo {
    public static void main(String[] args) {
        System.out.println("Hello Everyone");
        Example ex = new Example();
        ex.display();
    }
}
