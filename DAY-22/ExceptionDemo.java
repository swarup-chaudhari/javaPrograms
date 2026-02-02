public class ExceptionDemo {
    public static void main(String[] args) {
        try {
            System.out.println("Hello");
            int a = 10, b = 0;
            int c = a / b;
            int result = c;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Error");
        } finally {
            System.out.println("Upskill");
        }
        System.out.println("Main Method Ended");
    }
}
