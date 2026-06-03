package task4;
import java.util.*;
class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("LEAPYEAR CHECKER:");
        System.out.print("Enter year: ");
        int input = sc.nextInt();
        if((input % 4 == 0 && input % 100 != 0) || input % 400 == 0){
              System.out.println("The mentioned year is Leap Year");
        }
        else{
            System.out.println("It is not a Leap Year");
        }

        sc.close();
    }
}
