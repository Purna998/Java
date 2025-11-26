import java.util.Scanner;

public class wrapper{
    public static void main(String[] args) {
        String s="5";
        Integer i = Integer.parseInt(s);  // Conversion to Integer
        System.out.println("Integer value: " + i);
        Double d = Double.parseDouble(s);  // Conversion to Double
        System.out.println("Double value: " + d);
        char ch='o';
        if (ch>='a' && ch<='z' ) {
            System.out.println(ch + " is a letter.");
        } else if (Character.isDigit(ch)) {
            System.out.println(ch + " is a digit.");
        } else {
            System.out.println(ch + " is neither a letter nor a digit.");
        }
    }
}
