import java.utils.*;
public class inherit{
	String name="Purna acharya";
	void main()
	{
		System.out.println(name);
	}
}
class purna extends inherit{
	String name1="Lumbini Technological University";
	void again(){
	System.out.println(name1);	
}
	public static void main(){
		purna p=new purna();
		p.main();
		
	}
	
}