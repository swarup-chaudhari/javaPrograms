public class ThrowsDemo2 {
    static void numberCheck(int number) throws ArithmeticException {
        if (number % 2 == 0) {
            throw new ArithmeticException("Even Number");
        }
        System.out.println("Odd Number");
    }

    public static void main(String[] args) {
        try {
            numberCheck(22);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
