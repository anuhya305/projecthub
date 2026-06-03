package task25;
import java.util.*;
import java.util.HashMap;
public class hashmap {
    public static void main(String Args[]){
        HashMap<String,Integer> students=new HashMap<String,Integer>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Adding the names of the Students:");
        System.out.println("Enter the how many names of the students:");
        int n=sc.nextInt();
        sc.nextLine(); 
        for(int i=0;i<n;i++){
            System.out.println("Enter the name of the student:");
            String name=sc.nextLine();
            System.out.println("Enter the age of the student:");
            int age=sc.nextInt();
            sc.nextLine();
            students.put(name,age);
        }
        System.out.println(students);
        sc.close();
    }
    
}
