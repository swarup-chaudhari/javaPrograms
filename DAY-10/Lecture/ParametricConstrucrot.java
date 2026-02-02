package Lecture;

class Car1{
    String model;
    Car1(String m){
        model=m;
    }
}
public class ParametricConstrucrot {
    public static void main(String[] args) {
        Car1 car1=new Car1("Toyota");
        System.out.println(car1.model);
    }
}
