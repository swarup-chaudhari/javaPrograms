public class MultipleCatchDemo {
    public static void main(String[] args) {
        try {
            int arr[] = new int[3];
            arr[5] = 23;

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Index Out Of Bound Exception");
        } catch (ArithmeticException e) {
            System.out.println("Arithemetic Error");
        } catch (Exception e) {
            System.out.println("Error ");
        }

    }
}
