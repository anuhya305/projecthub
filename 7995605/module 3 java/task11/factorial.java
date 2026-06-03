import java.util.*;
class factorialcaluculator{
    public static void main(String Args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int number=sc.nextInt();
        long fact=1;
        for(int i=1;i<=number;i++){
            fact=fact*i;
        }
        System.out.println("Factorial of " + fact);
        sc.close();

    }
}