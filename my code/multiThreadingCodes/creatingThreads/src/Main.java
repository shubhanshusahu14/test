

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Runnable r1 = ()->{
            for(int i=1;i<=5;i++){
                System.out.println("thread 1" +" "+ i);
            }
        };
        Runnable r2 = ()->{
            for(int i=1;i<=5;i++){
                System.out.println("thread 2" +" "+ i);
            }
        };

        Thread thread1 = new Thread(r1);
        Thread thread2 = new Thread(r2);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        for(int i=0;i<5;i++) {
            Thread t1 = new Thread(() -> {
                System.out.println(Thread.currentThread().getName());
            });
            t1.start();
        }


    }
}