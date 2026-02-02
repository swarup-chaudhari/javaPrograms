package Lecture;

class A{
    A(){
        System.out.println("Parent Constructor");
    }
}
class B extends A{
    B(){
        super();
        System.out.println("Children Constructor");
    }
}
public class Demo2 {
    public static void main(String[] args) {
        new B();
    }
    
}
