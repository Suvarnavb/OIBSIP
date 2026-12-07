
import java.util.Scanner;

public class ATM {

    Scanner sc = new Scanner(System.in);
    Bank bank;

    ATM(Bank bank) {
        this.bank = bank;
    }

    void start() {

        Account account = null;
        int attempts = 0;

        while (attempts < 3) {

            System.out.println("\n===== ATM LOGIN =====");

            System.out.print("Enter User ID: ");
            String userId = sc.next();

            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            account = bank.login(userId, pin);

            if (account != null) {
                System.out.println("Login Successful!");
                break;
            } else {
                attempts++;
                System.out.println("Invalid User ID or PIN!");
                System.out.println("Attempts left: " + (3 - attempts));
            }
        }

        if (account == null) {
            System.out.println("Your account is locked. Try again later.");
            return;
        }

        int choice;

        do {

            System.out.println("\n===== ATM INTERFACE =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Transfer Money");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Your Balance: " + account.balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    int deposit = sc.nextInt();

                    if (deposit > 0) {
                        account.deposit(deposit);
                        System.out.println("Money deposited successfully!");
                        System.out.println("Updated Balance: " + account.balance);
                    } else {
                        System.out.println("Invalid amount!");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    int withdraw = sc.nextInt();

                    if (account.withdraw(withdraw)) {
                        System.out.println("Money withdrawn successfully!");
                        System.out.println("Remaining Balance: " + account.balance);
                    } else {
                        System.out.println("Insufficient balance or invalid amount!");
                    }
                    break;

                case 4:
                    account.showHistory();
                    break;

                case 5:
                    System.out.print("Enter receiver User ID: ");
                    String receiverId = sc.next();

                    Account receiver = bank.findAccount(receiverId);

                    if (receiver == null || receiver == account) {
                        System.out.println("Invalid receiver!");
                        break;
                    }

                    System.out.print("Enter transfer amount: ");
                    int amount = sc.nextInt();

                    if (account.withdraw(amount)) {

                        receiver.deposit(amount);

                        account.addTransaction("Transferred: " + amount + " to " + receiverId);
                        receiver.addTransaction("Received: " + amount + " from " + account.userId);

                        System.out.println("Money transferred successfully!");
                        System.out.println("Remaining Balance: " + account.balance);

                    } else {
                        System.out.println("Insufficient balance or invalid amount!");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }
}
