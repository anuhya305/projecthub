package task28;
import java.util.*;
import java.util.stream.*;
class Streamapi {
    public static void main(String Args[]){
        List<Integer>numbers=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        numbers.stream().filter(n->n%2==0).forEach(System.out::println);
    }
    
}
