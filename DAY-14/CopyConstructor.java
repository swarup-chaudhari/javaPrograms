class Car2{
    double prize;
    String brand;

    Car2(double prize,String brand){
        this.prize=prize;
        this.brand=brand;
    }

    Car2(Car2 c){
        this.prize=c.prize;
        this.brand=c.brand;
    }

    void show(){
        System.out.println(prize);
        System.out.println(brand);
    }


}
public class CopyConstructor {
    public static void main(String[] args) {

        Car2 c2=new Car2(1000000,"Mercidez");

        Car2 c3=new Car2(c2);
        c2.show();
        c3.show();
    
        
        
    }
}
