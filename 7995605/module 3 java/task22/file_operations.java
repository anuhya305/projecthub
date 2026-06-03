package task22;
import java.io.FileWriter;
import java.util.*;
public class file_operations {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("WRITING OPERATIONS");
        System.out.println("Enter the text:");
        String text=sc.nextLine();
        try{
           FileWriter writer= new FileWriter("output.txt");
           writer.write(text);
           writer.close();
           System.out.println("Text written to file successfully.");
        } catch (Exception e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
            sc.close();
        }
    }
    
}
