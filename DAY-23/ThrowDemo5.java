public class ThrowDemo5 {
    public static void main(String[] args) {
        int fact = 1;
        int num = 11;

        if (num>10) {
            throw new ArithmeticException("Number is too large");
            
        }
        for(int i=1;i<num;i++){
            fact=fact*i;
        }
        System.out.println("The Factorial is : "+fact);
    }
}
