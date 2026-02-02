class Engine {
    String type = "Petrol";
}

class Car {
    Engine e;

    Car(Engine e) {
        this.e = e;
    }

    void show() {
        System.out.println("Car engine : " + e.type);
    }
}

public class Aggregation2 {
    public static void main(String[] args) {
        Engine e=new Engine();
        Car c1=new Car(e);
        c1.show();
    }
}
