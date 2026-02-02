public class TypeCasting {
    public static void main(String[] args) {
        int a = 20;
        double b = a;

        // Implicit Type Casting

        System.out.println("Implicit Type Casting");
        System.out.println("RULES : Smaller → Larger type ,Automatic,No data loss.");
        System.out.println("int a = " + a);
        System.out.println("double b = " + b);

        // Explicit Type Casting

        double val1 = 34.789;
        int val2 = (int) val1;

        System.out.println("Explicit Type Casting");
        System.out.println("RULES : Larger → Smaller type,Manual,data loss.");
        System.out.println("double val1 = " + val1);
        System.out.println("int val2 = " + val2);
    }

}
