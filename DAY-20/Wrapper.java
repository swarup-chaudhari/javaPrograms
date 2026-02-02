public class Wrapper {
    public static void main(String[] args) {
        Character obj = 'A';
        char ch = obj;

        if (Character.isUpperCase(ch)) {
            System.out.println("The Character is in uppercase");
        } else {
            System.out.println("it is not in uppercase");
        }

    }
}
