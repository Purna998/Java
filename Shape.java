//Create an abstract class Shape with an abstract method draw(). Create a subclass Rectangle that extends Shape and implements the draw() method.Create a Rectangle object and call its draw() method.
abstract class Shape{
abstract void draw();
public static void main(String[]args){
	Rectangle rectangle=new Rectangle();
	rectangle.draw();
}
}
class Rectangle extends Shape{
	void draw(){
	System.out.println("Rectangle created");
	}
}