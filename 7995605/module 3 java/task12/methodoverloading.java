package task12;
import java.util.*;
public class methodoverloading {
    static int add(int a,int b){
        return a+b;
    }
    static double add(double v,double u){
        return v+u;
    }
    public static void main(String Args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int a=sc.nextInt();
        System.out.println("Enter the number");
        int b=sc.nextInt();
        System.out.println("Enter the value");
        double v=sc.nextDouble();
        System.out.println("Enter the value");
        double u=sc.nextDouble();
        System.out.println("Methodoverloading:" +(a+b));
        System.out.println("Methodoverloading" +(v+u));

        
    }
    
}
