package task14;
import java.util.*;
class arraysum {
    public static void main(String Args[]){
        System.out.print("Enter the size of the array:");
            Scanner sc=new Scanner(System.in);
            int size=sc.nextInt();
            int arr[]=new int[size];
            System.out.println("Enter the elements of the array:");
            for(int i=0;i<size;i++){
                arr[i]=sc.nextInt();
            }
            int sum=0;
            for(int i=0;i<size;i++){
                sum=sum+arr[i];
            }
            System.out.println("Sum of the array is:" + sum);
            double average=(double)sum/size;
            System.out.println("Average of the array is:" + average);
            sc.close();


    }   
}
