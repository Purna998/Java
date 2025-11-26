import java.util.*;

public class circle_area{
	public static void main(String[]args){
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter the radius of circle:");
	float r=sc.nextFloat();
	double area=Math.PI * Math.pow(r,2); 
//we hava to use double datatype for precision while using Math class//
	System.out.println("The area of circle :" +area);
	}
}