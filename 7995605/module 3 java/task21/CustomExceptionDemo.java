package task21;
import java.util.Scanner;
class InvalidAgeException extends Exception {

    public InvalidAgeException(String msg) {
        super(msg);
    }
}

public class CustomExceptionDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int studentAge = input.nextInt();

        try {
            if (studentAge < 18) {
                throw new InvalidAgeException(
                        "Student age should be 18 or above");
            }

            System.out.println("Student is Eligible");

        } catch (InvalidAgeException e) {

            System.out.println("Exception: " + e.getMessage());

        }

        input.close();
    }
}