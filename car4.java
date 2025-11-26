//In the Car class, create a constructor that calls the super() constructor of the Vehicle class. Add a final method type() in the Vehicle class that prints "Vehicle Type: Car". Create a Car object and call its type() method.
class vehicle{
	vehicle(){
	System.out.println("Hello sir constructor created!");
	}
	final void type(){
	System.out.println("Vehicle Type: Car");
	}
}
public class car4 extends vehicle{
	car4(){
	super();}
public static void main(String[]args){
	car4 obj=new car4();
	obj.type();
	
}
}