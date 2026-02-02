class AddOperation2 {
    int add(int a, int b) {
        return a + b;
    }
}

class Calculator2 {
    void calculate(AddOperation2 op) { // Method Parameter
        int result = op.add(15, 25);
        System.out.println(result);
    }
}

public class Asso {
    public static void main(String[] args) {
        AddOperation2 op = new AddOperation2();
        Calculator2 c1 = new Calculator2();
        c1.calculate(op);
    }
}