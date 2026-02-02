public class StringBufferReplaceDemo {
    public static void main(String[] args) {
        StringBuffer sb=new StringBuffer("Python Programming");
        sb.replace(0, 6, "java");
        System.out.println(sb);

    }
}
