package task40;

class VirtualThreadDemo {
    public static void main(String[] args)
            throws Exception{
        for(int i=1;i<=1000;i++){
            int num=i;
            Thread.startVirtualThread(
                    ()->{
                System.out.println(
                        "Thread "+num);
            });

        }

        Thread.sleep(2000);

    }

}