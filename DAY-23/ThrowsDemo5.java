public class ThrowsDemo5 {
    static void primeCheck(int number) throws ArithmeticException {
        boolean isprime = true;
        if (number <= 1) {
            isprime = false;

        } else {
            for (int i = 2; i <= Math.sqrt(number); i++) {

                if (number % i == 0) {
                    isprime = false;
                    break;

                }

            }
        }
        if (isprime) {
            throw new ArithmeticException("Prime Number");
        }
        System.out.println("Not Prime Number");

    }

    public static void main(String[] args) {
        try {
            primeCheck(4);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
