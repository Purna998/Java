//Create a class Student with name (String),age (int). Add a constructor that initializes these attributes using the this keyword. Write a method display() that prints the student details.
public class Student {
  String name;
  int age;

  public Student(String name, int age) {
    this.name = name;
    this.age = age;
  }

  void display() {
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Status: Single");

  }

  public static void main(String[] args) {
    Student s1 = new Student("John", 20);
    s1.display();
  }
}