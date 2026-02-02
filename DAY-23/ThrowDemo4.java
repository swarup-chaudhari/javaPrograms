public class ThrowDemo4 {
    public static void main(String[] args) {

        String name = null;

        if (name == null) {
            throw new NullPointerException("Empty String");

        }
        System.out.println("Non Empty String");

    }
}
