class Car1{
    int a;
    String b;
    
    Car1(int a,String b){
      a=a;
      b=b;
    }
    
}
public class ParametrizeConstructor1 {
    public static void main(String[] args) {
      Car1 c1=new Car1(10, "Swarup");
      System.out.println(c1.a);
      System.out.println(c1.b);
      
        
    }
}
