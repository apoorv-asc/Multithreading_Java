import java.util.concurrent.locks.ReentrantLock;

class TicketBooking{
    public final ReentrantLock lock = new ReentrantLock();
    int availableSeats = 0;

    public void bookTicket(String user){
        lock.lock();
        System.out.println("Lock acquired by " + user);
        try{
            if(availableSeats>0){
                availableSeats--;
                System.out.println("Ticket booked for " + user);
            }else{
                System.out.println("No seats available");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
            System.out.println("Lock released by " + user);
        }
    }
}


// Check Striver's Multithreading V5
//class ExpiringLock{
//    private static final ReentrantLock lock = new ReentrantLock();
//    public void tryExpiring{
//        boolean acquired  = lock.tryLock();
//        if(acquired){
//
//        }
//    }
//}

public class Locks {
}
