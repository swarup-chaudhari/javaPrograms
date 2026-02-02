public class SplitDemo{
    public static void main(String[] args) {
        
        String str="Java,Python,C++";

        String[] res=str.split(",");
        for(String lang:res){
            System.out.println(lang);
        }
    }
}