import java.util.Random;

public class Account {

    private String accountNumber;
    private String accountName;
    private String pinCode;
    private int balance;
    private int failedPinAttempts;
    private boolean isLocked;

    public Account(String accountName, String pinCode) {
        if (!isValidPin(pinCode)) {
            throw new IllegalArgumentException("Pin must contain exactly 4 digits");
        }
        this.accountNumber = generateAccountNumber();
        this.accountName = accountName;
        this.pinCode = pinCode;
        this.balance = 0;
    }

    public String getAccountName() {
        return accountName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public boolean verifyPin(String pin) {
        if (isLocked) {
            return false;
        }

        if (this.pinCode.equals(pin)) {
            failedPinAttempts = 0;
            return true;
        }

        failedPinAttempts++;

        if (failedPinAttempts >= 3) {
            isLocked = true;
        }
        return false;
    }

    private static String generateAccountNumber() {
        Random random = new Random();
        long number = 1_000_000_000L + random.nextInt(900_000_000);
        return String.valueOf(number);
    }

    public int deposit(int amount, String pin) {
        if (amount <= 0) {
            return balance;
        }

        if (verifyPin(pin)) {
            balance += amount;
        }

        return balance;
    }

    public int withdraw(int amount, String pin) {
        if (amount <= 0 || amount > balance) {
            return balance;
        }

        if (verifyPin(pin)) {
            balance -= amount;
        }

        return balance;
    }

    public boolean isValidPin(String pin) {
        return pin != null && pin.matches("[0-9]{4}");
    }

    public int getFailedPinAttempts() {
        return failedPinAttempts;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (verifyPin(oldPin) && isValidPin(newPin)) {
            pinCode = newPin;
            return true;
        }
        return false;
    }
}
