package task29;
import java.util.*;
import java.util.List;
record Student(String name,int age){}
public class records {
    public static void main(String Args[]){
        List<Student> students=new ArrayList<>();
        List.of(
            new Student("Alice",20),
            new Student("Bob",22),
            new Student("Charlie",19)
        ).forEach(students::add);
        students.stream().filter(s->s.age()>20).forEach(System.out::println);
    }
    
}
