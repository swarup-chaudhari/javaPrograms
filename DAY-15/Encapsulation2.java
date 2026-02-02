class Employee {
    private String name;
    private double salary;

    public void setName(String name){
        this.name=name;
    }
    public String getame(){
        return name;
    }
    public void setSalary(double salary){
        this.salary=salary;
    }

    public double GetSalary(){
        return salary;
    }

    
}

public class Encapsulation2 {
    public static void main(String[] args) {
        Employee e1=new Employee();
        e1.setName("Swarup");
        System.out.println(e1.getame());

        e1.setSalary(25000);
        System.out.println(e1.GetSalary());
    }
}
