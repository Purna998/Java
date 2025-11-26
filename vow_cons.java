import java.util.Scanner;

public class vow_cons {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);
       
        if (ch>='a' &&  ch<='z' || ch>='A' && ch<='Z') {    //alternate ch>='a' &&  ch<='z' || ch>='A' && ch<='Z' for Character.isLetter(ch)
            ch = Character.toLowerCase(ch);

            switch (ch) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    System.out.println(ch + " is a vowel.");
                    break;
                default:
                    System.out.println(ch + " is a consonant.");
                    break;
            }
        } else {
            System.out.println("The input is not a letter. Please enter a valid letter.");
        }
    }
}
