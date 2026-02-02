class Vehicle {
    void show() {
        System.out.println("Bike class 1");
    }
}

class Bike extends Vehicle {
    @Override
    void show() {
        System.out.println("Bike class 2");
    }
}

public class RunTimePoly {
    public static void main(String[] args) {
        Vehicle v = new Bike();
        v.show();

    }
}
