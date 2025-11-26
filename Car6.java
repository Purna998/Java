/*Create an interface Moveable with a method move(). Create a class Car that implements Moveable and overrides the move() method to print "Car is moving". In the main method, create a Car object and call its move() method.*/
interface Moveable{
void move();
}
class Car6 implements Moveable{
	public void move(){
	System.out.println("Car is moving");
	}
public static void main(String[]args){
	Car6 obj=new Car6();
	obj.move();
	}
}