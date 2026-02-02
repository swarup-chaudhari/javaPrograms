import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternMatcherDemo {
    public static void main(String[] args) {
        String phone = "9322245900";
        Pattern pattern = Pattern.compile("[6-9][0-9]{9}");
        Matcher matcher = pattern.matcher(phone);

        if (matcher.matches()) {
            System.out.println("Valid Number");

        } else {
            System.out.println("Invalid Number");
        }

    }
}
