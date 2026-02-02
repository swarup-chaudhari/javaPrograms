class AddOperation {
    int add(int a, int b) {
        return a + b;
    }
}

class Calculator {
    AddOperation op;

    Calculator(AddOperation op) { // Constructor Parameter
        this.op = op;
    }

    void calculate() {
        int result = op.add(15, 25);
        System.out.println(result);
    }
}

public class Aggregation {
    public static void main(String[] args) {
        AddOperation op = new AddOperation();
        Calculator c1 = new Calculator(op);
        c1.calculate();
    }
}
