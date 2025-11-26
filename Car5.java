//Create a subclass SUV that inherits from Car and overrides the start() method to print "SUV starts". Create an SUV object and call its start() method.
public class Car5{
	void start(){
	System.out.println("Car starts");
	}
public static void main(String[]args){
	SUV obj=new SUV();
	obj.start();
}
}
class SUV extends Car5{
	void start(){
	System.out.println("SUV starts");
	}

}