//Add a method startEngine to the Car class that prints "Engine started". Call this method from the main method.
public class car1{
	int year=2002;
	void bmw(){
	System.out.println("Engine started");
	}
	public static void main(String[]args){
		car1 ferari=new car1();
		System.out.println("Year initialized at first:"+ferari.year);
		ferari.bmw();
	}
}