package task41;
import java.util.concurrent.*;
class CallableDemo {
    public static void main(String[] args)
            throws Exception{
        ExecutorService service=
                Executors.newFixedThreadPool(3);

        Callable<Integer> task=
                ()->{

            return 10*10;

        };
        Future<Integer> result=
                service.submit(task);

        System.out.println(
                result.get());

        service.shutdown();
    }

}