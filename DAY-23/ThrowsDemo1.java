public class ThrowsDemo1 {
    static void checkAge(int age) throws ArithmeticException {
        if (age >= 18) {
            throw new ArithmeticException("Eligible to Vote");

        }
        System.out.println("Not Eligible to Vote");
    }

    public static void main(String[] args) {
        try {
            checkAge(20);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

    }
}
