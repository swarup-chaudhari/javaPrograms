class Fruit {
    void show() {
        System.out.println("Parent Class");
    }
}

class Apple extends Fruit {
    void show2() {
        System.out.println("Apple Class");
    }
}

class Mango extends Fruit {
    void show3() {
        System.out.println("Mango Class");
    }
}

public class HierrarchicalInheritance {
    public static void main(String[] args) {
        Apple a = new Apple();
        a.show2();
        a.show();

        Mango m = new Mango();
        m.show3();
        m.show();

    }
}
