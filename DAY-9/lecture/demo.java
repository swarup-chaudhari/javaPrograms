package lecture;

class Car{
    String brand;
    int speed;

    void accelereate(){
        speed+=10;
    }
    void display(){
        System.out.println(brand+" Speed : "+speed);
    }


}

public class demo {
    public static void main(String[] args) {
        Car c1=new Car();
        Car c2=new Car();
        c1.brand="Mahindra";
        c1.speed=120;
        
        c1.accelereate();
        c1.display();
        
        c2.brand="BMW";
        c2.speed=180;

        c2.accelereate();
        c2.display();
        
        
    }
}
