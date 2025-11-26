import java.math.BigInteger;

public class factorial {
    public static void main(String[] args) {
        BigInteger factorial = BigInteger.ONE;

        for (int i = 1; i <= 20; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }

        System.out.println("Factorial of 20: " + factorial);
    }
}
