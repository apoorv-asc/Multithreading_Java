import java.util.concurrent.atomic.AtomicInteger;

// Synchronized function
class PurchaseCounter{
    int count =0;
    public synchronized void increaseCount(){
        count++;
    }
}

// Synchronized Lock
class PaymentCounter{
    int count =0;
    void increaseCount(){
        synchronized (this){
            count++;
        }
    }
}

class PurchaseAtomicCounter{
    AtomicInteger count  = new AtomicInteger(0);
    public void incrementCount(){
        int prev, next;
        do{
            prev = count.get();
            next = prev+1;
        }while(!count.compareAndSet(prev,next));
    }
}

public class RaceConditions {
    public static void main(String args[]) throws InterruptedException{
        PurchaseCounter counter = new PurchaseCounter();
        Runnable purchaseTask = ()->{
            for(int x=0;x<1000;x++){
                counter.increaseCount();
            }
        };

        Thread t1_purchase = new Thread(purchaseTask);
        Thread t2_purchase = new Thread(purchaseTask);

        t1_purchase.start();
        t2_purchase.start();

        t1_purchase.join();
        t2_purchase.join();

        PaymentCounter paymentCounter = new PaymentCounter();
        Runnable paymentTask = ()->{
            for(int x=0;x<1000;x++){
                paymentCounter.increaseCount();
            }
        };

        Thread t1_payment = new Thread(paymentTask);
        Thread t2_payment = new Thread(paymentTask);

        t1_payment.start();
        t2_payment.start();

        t1_payment.join();
        t2_payment.join();

        PurchaseAtomicCounter purchaseAtomicCounter = new PurchaseAtomicCounter();
        Runnable purchaseAtomicTask = ()->{
            for(int x=0;x<1000;x++){
                purchaseAtomicCounter.incrementCount();
            }
        };

        Thread t1_purchaseAtomic = new Thread(purchaseAtomicTask);
        Thread t2_purchaseAtomic = new Thread(purchaseAtomicTask);

        t1_purchaseAtomic.start();
        t2_purchaseAtomic.start();

        t1_purchaseAtomic.join();
        t2_purchaseAtomic.join();

        System.out.println("Purchase Counter : " + counter.count);
        System.out.println("Payment Counter : " + paymentCounter.count);
        System.out.println("Purchase Atomic Counter : " + purchaseAtomicCounter.count);
    }
}
