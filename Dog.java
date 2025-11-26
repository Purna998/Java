//Use the Animal reference to hold a Dog object and call the sound() method to demonstrate dynamic method dispatch
class Animal{
	void sound(){
	System.out.println("Here Which animal");
	}
}
class Dog extends Animal{
	void sound(){
	System.out.println("Here Dog barks sir ok");
	}
	public static void main(String[]args){
	Animal obj=new Dog();
	obj.sound();
}
}
