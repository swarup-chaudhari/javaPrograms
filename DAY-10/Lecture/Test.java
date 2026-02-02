package Lecture;

class Order{
    static{
        System.out.println("Static Block");
    }
    Order(){
        System.out.println("Default Constructor");
    }

}
public class Test {
    public static void main(String[] args) {
        new Order();
        new Order();
    }    
}
