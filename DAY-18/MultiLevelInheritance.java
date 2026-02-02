class GrandParent {
    void house() {
        System.out.println("Owns a house");
    }
}

class Parent extends GrandParent {
    void car() {
        System.out.println("Owns a car");
    }
}

class Child extends Parent {
    void bike() {
        System.out.println("Owns a bike");
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args) {
        Child c=new Child();
        c.house();
        c.car();
        c.bike();

    }
}
