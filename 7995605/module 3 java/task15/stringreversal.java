package task15;
import java.util.*;
public class stringreversal {
    public static void main(String Args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
        String str=sc.nextLine();
        String reversed="";
        for(int i=str.length()-1;i>=0;i--){
            reversed=reversed+str.charAt(i);
        }
        System.out.println("Reversed string is:" + reversed);
        sc.close();
    }
    
}
