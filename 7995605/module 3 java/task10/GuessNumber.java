package task10;
import java.util.Scanner;
import java.util.Random;
class GuessNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int target = random.nextInt(100) + 1;
        int guess;
        do{
            System.out.print("Guess number (1-100): ");
            guess = sc.nextInt();
            if(guess > target)
                System.out.println("Too High");
            else if(guess < target)
                System.out.println("Too Low");
            else
                System.out.println("Correct Guess!");

        }while(guess != target);
        sc.close();
    }
}

