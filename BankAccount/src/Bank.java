import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(String accountName, String pinCode) {
        Account account = new Account(accountName, pinCode);

        accounts.add(account);
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public String getAccountNumber(int index) {
        return accounts.get(index).getAccountNumber();
    }
}
