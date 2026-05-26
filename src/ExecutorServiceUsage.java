import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceUsage {
    private static final ExecutorService executor = Executors.newFixedThreadPool(5);

    public static void sendMail(String mail){
        executor.execute(()->{
            try{
                System.out.println("Sending mail to " + mail + Thread.currentThread().getName());
                Thread.sleep(5000);
                System.out.println("Mail sent to "+ mail);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }


    public static void main(String[] args){
        for(int x=0;x<25;x++){
            sendMail("apoorv"+x+"@gmail.com");
        }
        executor.shutdown();
    }
}
