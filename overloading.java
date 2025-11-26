//Add an overloaded method setYear to the Car class that takes a String and int. Demonstrate the use of both methods in the main method.

public class overloading{
	void setYear(String name, int year){
	System.out.println("Name of Vehicle:"+name);
	System.out.println("Year of Vehicle:"+year);
	}
	void setYear(String name, double num){
	System.out.println("Name of Vehicle:"+name);
	System.out.println("Number of Vehicles:"+num);
	}
public static void main(String[]args){
	overloading obj=new overloading();
	obj.setYear("Ferrari",2016);
	obj.setYear("BMW", 2.67);
	}
}