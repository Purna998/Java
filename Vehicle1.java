//Create a subclass Bike that inherits from Vehicle and overrides the start() method to print "Bike starts". Create a Bike object and call its start() method.
public class Vehicle1{
	void start(){
	System.out.println("Vehicle starts");
	}
public static void main(String[]args){
	Bike obj=new Bike();
	obj.start();
}
}
class Bike extends Vehicle1{
	void start(){
	System.out.println("Bike starts");
	}

}