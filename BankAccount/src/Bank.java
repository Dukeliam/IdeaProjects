import java.util.ArrayList;

public class Bank {

    private String name;
    private ArrayList<Account> accounts = new ArrayList<>();

    public Bank(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Account registerCustomer(String accountName, String pinCode) {
        Account account = new Account(accountName, pinCode);

        accounts.add(account);

        return account;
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

    public void removeAccount(String accountNumber, String pin) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return;
        }

        if (account.verifyPin(pin)) {
            accounts.remove(account);
        }
    }

    public void deposit(String accountNumber, int amount) {

        Account account = findAccount(accountNumber);

        
    }
}
