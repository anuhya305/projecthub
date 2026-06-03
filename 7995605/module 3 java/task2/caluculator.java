package task2;
import java.util.*;
class caluculator{
    public static void main(String Args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to the caluculator");
        System.out.println("Enter the first Number");
        double num1=sc.nextDouble();
        System.out.println("Enter the second number");
        double num2=sc.nextDouble();
        System.out.println("Choose the operations:");
        System.out.println("Addition: Enter 1");
        System.out.println("substraction: Enter 2");
        System.out.println("multiplication: Enter 3");
        System.out.println("division: Enter 4");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Result "+(num1+num2));
                break;
            case 2:
                System.out.println("Result "+(num1-num2));
                break;
            case 3:
                System.out.println("Result "+(num1*num2));
                break;
            case 4:
                if(num2!=0)
                System.out.println("Result "+(num1/num2));
                break;
            default:
                System.out.println("Invalid choice");


        }
        sc.close();

    }
}