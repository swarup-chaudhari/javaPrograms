public class Encapsulation1 {
    private int rollno;
    private String name;

    void setRollNo(int rollno) {
        this.rollno = rollno;
    }

    public int getRollNo() {
        return rollno;
    }

    public void setName(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    public static void main(String[] args) {
        Encapsulation1 e1=new Encapsulation1();
        e1.setRollNo(27);
        System.out.println(e1.getRollNo());

        e1.setName("Swarup");
        System.out.println(e1.getName());
    }
}