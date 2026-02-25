class BankAccount {

    private int balance = 1000;

    // FIXED VERSION (synchronized)
    public synchronized void withdraw(int amount) {

        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " is withdrawing...");

            // Simulate delay to increase race condition chance
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            balance -= amount;
            System.out.println("Remaining balance: " + balance);
        } else {
            System.out.println("Not enough money for " + Thread.currentThread().getName());
        }
    }
}

public class RaceCondition {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        Runnable task = () -> account.withdraw(700);

        Thread husband = new Thread(task, "Husband");
        Thread wife = new Thread(task, "Wife");

        husband.start();
        wife.start();
    }
}