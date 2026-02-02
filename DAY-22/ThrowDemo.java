public class ThrowDemo {
    public static void main(String[] args) {
        int age = 15;

        if (age < 18) {
            throw new ArithmeticException("Not Eligibe to Vote");

        }
    }

}
