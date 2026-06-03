package task3;
import java.util.*;
class evenodd {
    public static void main(String Args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("EVEN AND ODD CHECKER");
        System.out.println("Enter the number:");
        int num1=sc.nextInt();
        if(num1%2==0){
            System.out.println(num1 + " is EVEN");
        }else{
            System.out.println(num1 + " 3is Odd");
        }
        sc.close();
    }
    
}
