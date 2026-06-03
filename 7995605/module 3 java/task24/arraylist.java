package task24;
import java.util.*;

class arraylist {
    public static void main(String Args[]){
        Scanner sc=new Scanner(System.in);
        ArrayList<String> students=new ArrayList<String>();
        System.out.println("Adding the names of the Students:");
        System.out.println("Enter the how many names of the students:");
        int n=sc.nextInt();
        sc.nextLine(); 
        for(int i=0;i<n;i++){
            System.out.println("Enter the name of the student:");
            students.add(sc.nextLine());
        }
        System.out.println(students);
        sc.close();

    }
    
}
