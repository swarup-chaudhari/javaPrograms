public class PrivateConstructor {
    int x;
    String name;
    private PrivateConstructor(){
        x=10;
        name="Swarup";
    }
    void display(){
        System.out.println(x);
        System.out.println(name);
    }

    public static void main(String[] args) {
        PrivateConstructor privateConstructor=new PrivateConstructor();
        privateConstructor.display();
    }
}
