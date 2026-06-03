package task30;
import java.util.*;
public class patternmatching {
    static void check(Object obj){
        switch(obj){
            case Integer i -> System.out.println("The object is an Integer: "+i);
            case String s -> System.out.println("The object is a String: "+s);
            default -> System.out.println("The object is of unknown type");
        }
    }
    public static void main(String Args[]){
        System.out.println("Pattern Matching in Java:");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of objects:");
        int n=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++){
            System.out.println("Enter object " + (i + 1) + ":");
            Object obj=sc.nextLine();
            Object obj2;
            try {
                obj2 = Integer.parseInt(obj.toString());
            } catch (NumberFormatException e) {
                obj2 = obj;
            }
            check(obj2);
        }
    }
}