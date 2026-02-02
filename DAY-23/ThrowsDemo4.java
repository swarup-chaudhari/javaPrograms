public class ThrowsDemo4 {
    static void stringCheck(String name) throws NullPointerException{
        if (name==null) {
            throw new NullPointerException("Empty String ");
            
        }
        System.out.println("The Length is : "+name.length());
    }
    public static void main(String[] args) {
        try{
            stringCheck(null);
        }catch(NullPointerException e){
            System.out.println(e.getMessage());
        }
    }
}
