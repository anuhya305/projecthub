package task19;

public interface ineterface {
    void perform();
}
class Teacher implements ineterface{
    public void perform(){
        System.out.println("Teacher is performing the task");
    }
}
 class Student implements ineterface{
    public void perform(){
        System.out.println("Student is performing the task");
    }
}