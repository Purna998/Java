import java.util.*;
public class arith{
	public static void main(String[]args){
		int a,b,sum,sub,mul;
		float div;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers:");
		a=sc.nextInt();
		b=sc.nextInt();
		
		sum=a+b;
		System.out.println("The sum of "+a+" and"+b+":"+sum);
		
		sub=a-b;
		System.out.println("The sum of "+a+" and"+b+":"+sub);

		mul=a*b;
		System.out.println("The sum of "+a+" and"+b+":"+mul);

		div=(float)a/b;
		System.out.println("The sum of "+a+" and"+b+":"+div);
		
	}
}