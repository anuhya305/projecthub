package task27;
import java.util.*;
class lambda {
    public static void main(String Args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the how many names of the students:");
        int n=sc.nextInt();
        sc.nextLine(); 
        List<String>Students=new ArrayList<>();
        System.out.println("Enter the name of the student:");
        for(int i=0;i<n;i++){
            String name=sc.nextLine();
            Students.add(name);
        }
        Collections.sort(Students,(s1,s2)->s1.compareTo(s2));
        System.out.println(Students);
        sc.close();
    }

    
}
