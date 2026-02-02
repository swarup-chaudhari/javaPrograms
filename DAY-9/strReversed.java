public class strReversed {
    public static void main(String[] args) {
        int i;
        String str="Swarup";
        System.out.println("The Original String is : "+str);
        System.out.println("The Reversed String is : ");
        for(i=str.length()-1;i>=0;i--){
            System.out.print(str.charAt(i));
        }
        
    }
    
}
