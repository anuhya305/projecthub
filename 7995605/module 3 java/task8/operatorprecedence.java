package task8;
import java.util.Scanner;

public class operatorprecedence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        System.out.println("=== Operator Precedence Tester ===");
        System.out.println("We will calculate: (Num1 Op1 Num2 Op2 Num3)");
        System.out.print("Enter first number (Num1): ");
        int num1 = sc.nextInt();
        System.out.print("Enter first operator (+, -, *, /): ");
        char op1 = sc.next().charAt(0);     
        System.out.print("Enter second number (Num2): ");
        int num2 = sc.nextInt();
        System.out.print("Enter second operator (+, -, *, /): ");
        char op2 = sc.next().charAt(0);
        System.out.print("Enter third number (Num3): ");
        int num3 = sc.nextInt();
        System.out.println("\n--- Results ---");
        if (op1 == '+' && op2 == '*') {
            int result = num1 + num2 * num3;
            System.out.println("Equation: " + num1 + " + " + num2 + " * " + num3);
            System.out.println("Java evaluated (" + num2 + " * " + num3 + ") first.");
            System.out.println("Final Result: " + result);
        } else if (op1 == '*' && op2 == '+') {
            int result = num1 * num2 + num3;
            System.out.println("Equation: " + num1 + " * " + num2 + " + " + num3);
            System.out.println("Java evaluated (" + num1 + " * " + num2 + ") first.");
            System.out.println("Final Result: " + result);
            
        } else {
            System.out.println("Try entering a mix of '+' and '*' to see precedence in action!");
        }

        sc.close();
    }
}