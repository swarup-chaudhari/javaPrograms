public class ArithemeticExceptionDemo {
    public static void main(String[] args) {
        try {
            int x = 10;
            int y = 0;
            int result = x / y;

        } catch (ArithmeticException e) {
            System.out.println("Divide By Zero Exception");
        }

    }
}