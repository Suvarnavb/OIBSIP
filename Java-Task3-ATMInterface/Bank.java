
import java.util.ArrayList;

public class Bank {

    ArrayList<Account> accounts = new ArrayList<>();

    void addAccount(Account account) {
        accounts.add(account);
    }

    Account login(String userId, int pin) {

        for (Account account : accounts) {

            if (account.userId.equals(userId) && account.pin == pin) {
                return account;
            }
        }

        return null;
    }

    Account findAccount(String userId) {

        for (Account account : accounts) {

            if (account.userId.equals(userId)) {
                return account;
            }
        }

        return null;
    }
}
