//Add a constructor to the Car class to initialize make and year. Create an object using this constructor and print the values.
public class car2{
	int year;
	String make;
	
// constructor initializing
	car2(String make,int year){
		this.make=make;
		this.year=year;
	}
	public static void main(String[]args){
		car2 ferari=new car2("Rolceroyce",2004);
		System.out.println("Car make:"+ferari.make);
		System.out.println("Year initialized at first:"+ferari.year);
		
	}
}