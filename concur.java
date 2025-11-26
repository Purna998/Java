import java.util.*;
public class concur {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("How much Rupees do you want to convert?");
        double NPR = obj.nextDouble();
        double INR,USD,Yen,Yuan,Peso;
        System.out.println("In which currency among following do you want to convert?\n 1.INR\n 2.USD\n 3.Yen\n 4.Yuan\n 5.Peso");
        int cur = obj.nextInt();
        switch (cur){
            case 1:
                INR=NPR/1.6;
                System.out.println("NPR "+NPR+"=INR "+INR);
        }
    }
}
