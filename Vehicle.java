//Create a class Vehicle with a method start() that prints "Vehicle starts".Create a subclass Car that inherits from Vehicle and overrides the start() method to print "Car starts".Create a Car object and call its start() method
public class Vehicle{
	void start(){
	System.out.println("Vehicle starts");
	}
public static void main(String[]args){
	Car obj=new Car();
	obj.start();
}
}
class Car extends Vehicle{
	void start(){
	System.out.println("Car starts");
	}

}