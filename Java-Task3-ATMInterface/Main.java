
public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank();

        Account account1 = new Account("12345", 1234, 5000);
        Account account2 = new Account("67890", 5678, 3000);

        bank.addAccount(account1);
        bank.addAccount(account2);

        ATM atm = new ATM(bank);
        atm.start();
    }
}
