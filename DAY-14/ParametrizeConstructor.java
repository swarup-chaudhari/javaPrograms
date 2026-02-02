class Car{
    double prize;
    String brand;

    Car(double prize,String brand){
        this.prize=prize;
        this.brand=brand;
    }

}
public class ParametrizeConstructor {
    public static void main(String[] args) {
        Car c1=new Car(5000000, "BMW");
        System.out.println(c1.prize);
        System.out.println(c1.brand);
        
    }
}
