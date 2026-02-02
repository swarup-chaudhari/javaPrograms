public class ThrowsDemo3 {

    static void factCheck(int number) {
        int fact = 1;
        int size = 11;
        if (number >= size) {
            throw new ArithmeticException("Number is too long to find factorial");
        }
        for (int i = 1; i <= number; i++) {
            fact = fact * i;
        }
        System.out.println("The Factorial is : " + fact);
    }

    public static void main(String[] args) {
        try {
            factCheck(7);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
