package task20;
import java.util.Scanner;
public class trycatch {
    public static void main(String Args[]){
        Scanner sc=new Scanner(System.in);
        try{
            System.out.print("Enter the first student's name:");
            String name1=sc.nextLine();
            System.out.print("Enter the first student's age:");
            int age1=sc.nextInt();
        }catch(Exception e){
            System.out.println("Invalid input. Please enter valid data.");
        }
        finally{
            sc.close();
        }
    }
    
}
