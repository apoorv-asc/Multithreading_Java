import java.util.concurrent.*;

class SMS implements Runnable{
    @Override
    public void run(){
        try {
            Thread.sleep(3000);
            System.out.println("SMS Sent");
        } catch (InterruptedException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}

class Mail extends Thread{
    @Override
    public void run(){
        try{
            Thread.sleep(2000);
            System.out.println("Mail Sent");
        }catch (InterruptedException e){
            throw new RuntimeException(e.getMessage());
        }
    }
}

class Alert implements Callable<String>{
    @Override
    public String call() throws InterruptedException{
        Thread.sleep(5000);
        return "Alert Sent";
    }
}

public class Multithreading_ways {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("Sending SMS");
        Thread smsThread = new Thread(new SMS());
        smsThread.start();

        System.out.println("Sending Mail");
        Mail mailThread = new Mail();
        mailThread.start();

        System.out.println("Sending Alert");
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Alert alert = new Alert();
        Future<String> alertFuture = executor.submit(alert);
        try{
            String res = alertFuture.get();
            System.out.println(res);
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }

        smsThread.join();
        mailThread.join();
        executor.shutdown();


        Runnable task = new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(2000); // Simulate delay
                    System.out.println("Task completed using direct Runnable.");
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        };

        // Create and start the thread
        Thread thread = new Thread(task);
        thread.start();

        Runnable lamdaTask = () -> {
            try {
                Thread.sleep(2000); // Simulate delay
                System.out.println("Task completed using Lambda expression.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        // Create and start the thread
        Thread lamdaThread = new Thread(lamdaTask);
        lamdaThread.start();
    }
}
