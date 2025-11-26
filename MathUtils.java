import java.util.Scanner;
public class MathUtils {
    int factorial(int num) {
        if (num == 0) {
            return 1;
        } else {
            return num * factorial(num - 1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
    
        MathUtils obj = new MathUtils();
        int result = obj.factorial(num);
        System.out.println("Factorial: " + result);
    }
}
