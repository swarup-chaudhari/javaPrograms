public class CompileTimePoly {
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b, double c) {
        return a + b + c;
    }

    static Float add(float a, float b, float c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        CompileTimePoly c1 = new CompileTimePoly();
        System.out.println(c1.add(34, 45));
        System.out.println(c1.add(40.0, 30.0, 20.0));
        System.out.println(c1.add(15.23f, 34.78f, 65.98f));

    }
}
