class Heart {
    void beat() {
        System.out.println("Heart is beating");
    }
}

class Human {
    Heart h1 = new Heart();//Object created inside another class 

    void alive() {
        h1.beat();
    }
}

public class Composition2 {
    public static void main(String[] args) {
        Human h2 = new Human();
        h2.alive();
    }
}
