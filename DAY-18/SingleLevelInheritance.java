class Animal {
    void eat() {
        System.out.println("Animal Eats");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

public class SingleLevelInheritance {
    public static void main(String[] args) {
        Dog d1=new Dog();
        d1.eat();
        d1.sound();
       
    }
}
