class AddOperation1 {
    int add(int a, int b) {
        return a + b;
    }
}

class Calculator1 {
    AddOperation1 a1 = new AddOperation1();

    void calculate() {
        int result = a1.add(34, 56);
        System.out.println(result);

    }

}

public class Composition {
    public static void main(String[] args) {
        Calculator1 c1 = new Calculator1();
        c1.calculate();

    }
}
