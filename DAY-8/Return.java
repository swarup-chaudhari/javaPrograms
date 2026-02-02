public class Return {
    static String show(int num){
        if(num%2==0){
            return "Even";
        }
        return "Odd";

    }

    public static void main(String[] args) {
        System.out.println(show(4));

    }
}
