package task17;

import java.util.Scanner;
class Student{
    String name;
    int age;
    String grade;
    int rollNumber;
    void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Roll Number: " + rollNumber);
    }
}
class StudentInfo{
    public static void main(String Args[]){
        Student student1=new Student();
        student1.name="manu";
        student1.age=21;
        student1.grade="A";
        student1.rollNumber=101;
        student1.displayInfo();
        Student student2=new Student();
        student2.name="soumya";
        student2.age=22;
        student2.grade="B";
        student2.rollNumber=102;
        student2.displayInfo();
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the name of the student:");
        String name=sc.nextLine();
        System.out.print("Enter the age of the student:");
        int age=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the grade of the student:");
        String grade=sc.nextLine();
        System.out.print("Enter the roll number of the student:");
        int rollNumber=sc.nextInt();
        System.out.println("Student Information:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Roll Number: " + rollNumber);
        sc.close();

    }
}