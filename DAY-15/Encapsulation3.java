class BankOperation{
    private double salary;
    private double deposite;

    public void setSalary(double salary){
        this.salary=salary;
    }
    public double GetSalary(){
        return salary;
    }

    
    public void setDeposite(double deposite){
        this.deposite=deposite;
    }
    public double getDeposite(){
        return(salary=salary+deposite);
    }
}
public class Encapsulation3 {
    public static void main(String[] args) {
        BankOperation b1=new BankOperation();
        b1.setSalary(25000);
        System.out.println(b1.GetSalary());

        b1.setDeposite(2000);
        System.out.println(b1.getDeposite());
    }
    
}
