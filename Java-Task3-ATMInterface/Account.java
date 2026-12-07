
import java.util.ArrayList;

public class Account {

    String userId;
    int pin;
    int balance;

    ArrayList<Transaction> history = new ArrayList<>();

    Account(String userId, int pin, int balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    void deposit(int amount) {
        balance = balance + amount;
        history.add(new Transaction("Deposited: " + amount));
    }

    boolean withdraw(int amount) {

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            history.add(new Transaction("Withdrawn: " + amount));
            return true;
        }

        return false;
    }

    void addTransaction(String message) {
        history.add(new Transaction(message));
    }

    void showHistory() {

        System.out.println("===== TRANSACTION HISTORY =====");

        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : history) {
                System.out.println(t);
            }
        }
    }
}
