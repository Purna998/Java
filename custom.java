import java.util.Scanner;
class InvalidAgeException extends Exception {
    InvalidAgeException(String err) {
        super(err);}}
class custom {
    void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("You have to be at least 18 years old.");
        } else {
            System.out.println(age + ": Valid Age");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        custom obj = new custom();
        try {
            System.out.println("Enter your Age:");
            int age = sc.nextInt();
            obj.checkAge(age);
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());}}
}
