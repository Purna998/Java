//Create an outer class Outer with an inner class Inner.The Inner class should have a method display() that prints a message.
public class outer{
	public static void main(String[]args){
	Inner obj=new Inner();
	obj.display();
}
public static class Inner{
	void display(){
	System.out.println("Hello Sir!");
	}
}
}
