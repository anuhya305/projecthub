package task5;
import java.util.*;
public class multiply {
    public static void main(String Args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("MULTIPLICATION TABLES");
        System.out.println("Enter the number: ");
        int n=sc.nextInt();
        for(int i=1;i<20;i++){
            System.out.println(n + "x" + i + "=" +(n*i));
        }
        sc.close();


    }
    
}
