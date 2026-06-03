package task18;

class Student{
    void display(){
        System.out.println("Student Information");

    }
}
class CollegeStudent extends Student{
    void display(){
        System.out.println("College Student Information");
    }
}
class Inheritance{
    public static void main(String Args[]){
        Student student=new Student();
        student.display();
        CollegeStudent collegeStudent=new CollegeStudent();
        collegeStudent.display();
    }
}