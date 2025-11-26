import java.util.*;
public class cmd_line_args{
	public static void main(String[]args){
		int i;
		System.out.println("Command arguments are:");
		for(i=0;i<args.length;i++){
		System.out.println("args:"+args[i]);
		}
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your name:");
	String name=sc.nextLine();
	
	System.out.println("Enter your age:");
	int age=sc.nextInt();
	System.out.println("Hello" +name+"!");
	
	}
}