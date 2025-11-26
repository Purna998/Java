//Add a static field count to the Car class to keep track of the number of Car objects. Increment count in the constructor. Add a static method getCount to return the value of count. Print the count in the main method.
public class car3 {
    static int count = 0;

    // Constructor to increment count
    car3() {
        count++;
    }

    // Static method to return count
    static int getCount() {
        return count;
    }
    public static void main(String[] args) {
        // Creating two instances of car3 class
        car3 myobj1 = new car3();
        car3 myobj2 = new car3();
        // Calling static method getCount to print the count
        System.out.println("Number of Car objects: " + car3.getCount());
    }
}
