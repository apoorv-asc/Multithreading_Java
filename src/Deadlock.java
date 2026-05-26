import java.util.Arrays;

class BankAccount{
    private String name;
    int balance;
    int id;

    BankAccount(String name,int balance,int id){
        this.balance = balance;
        this.name = name;
        this.id = id;
    }
    synchronized void deposit(int amt){
        this.balance += amt;
    }
    synchronized void withdraw(int amt){
        this.balance -= amt;
    }

    public String getName() {
        return this.name;
    }
}

class Transfer implements Runnable{
    BankAccount from;
    BankAccount to;
    private int amount;

    public Transfer(BankAccount from, BankAccount to, int amount) {
        this.from = from;
        this.to = to;
        this.amount = amount;
    }

    @Override
    public void run() {
//        Sorting with id to end circular wait and using locks[0] and locks[1] in synchronized blocks
        BankAccount[] locks = new BankAccount[]{from,to};
        Arrays.sort(locks,(x,y)-> {
            return Integer.compare(x.id, y.id);
        });
        synchronized (locks[0]){
            System.out.println("Withdrawing Rs. " + amount + " from " + from.getName());
            from.withdraw(amount);
            synchronized (locks[1]){
                System.out.println("Depositing Rs." + amount + " to " + to.getName());
                to.deposit(amount);
            }
        }
    }
}

public class Deadlock {
    public static void main(String[] args) throws InterruptedException {
        BankAccount User_1 = new BankAccount("User_1",1000,100);
        BankAccount User_2 = new BankAccount("User_2",1500,101);

        Thread t1 = new Thread(new Transfer(User_1,User_2,100));
        Thread t2 = new Thread(new Transfer(User_2,User_1,200));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("User_1 final balance : " + User_1.balance);
        System.out.println("User_2 final balance : " + User_2.balance);
    }
}
