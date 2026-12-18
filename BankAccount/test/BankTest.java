import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BankTest {

    @Test
    public void testThatBankHasAName() {
        Bank bank = new Bank("Access Bank");

        Assertions.assertEquals("Access Bank", bank.getName());
    }

    @Test
    public void testThatBankCanFindAnAccount() {
        Bank bank = new Bank("Access Bank");

        bank.registerCustomer("Williams", "1234");

        String accountNumber = bank.getAccountNumber(0);
        Account account = bank.findAccount(accountNumber);
        Assertions.assertNotNull(account);
    }

    @Test
    public void testThatBankCanRegisterCustomer() {
        Bank bank = new Bank("Access Bank");

        Account account = bank.registerCustomer("Williams", "1234");

        Assertions.assertNotNull(account);
        Assertions.assertEquals("Williams", account.getAccountName());
        Assertions.assertEquals(1, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankReturnsNullWhenAccountDoesNotExist() {
        Bank bank = new Bank("Access Bank");

        Account account = bank.findAccount("1234567890");
        Assertions.assertNull(account);
    }

    @Test
    public void testThatBankCanCountAccounts() {
        Bank bank = new Bank("Access Bank");

        bank.registerCustomer("Williams", "1234");
        bank.registerCustomer("John", "5678");
        Assertions.assertEquals(2, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankCanDepositIntoAnAccount() {
        Bank bank = new Bank("Access Bank");

        Account account = bank.registerCustomer("Williams", "1234");

        bank.deposit(account.getAccountNumber(), 5000);

        Assertions.assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatAddingAnAccountIncreasesAccountCount() {
        Bank bank = new Bank("Access Bank");

        Assertions.assertEquals(0, bank.getNumberOfAccounts());
        bank.registerCustomer("Williams", "1234");
        Assertions.assertEquals(1, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankFindsTheCorrectAccount() {
        Bank bank = new Bank("Access Bank");

        bank.registerCustomer("Williams", "1234");
        bank.registerCustomer("John", "5678");

        String accountNumber = bank.getAccountNumber(1);
        Account account = bank.findAccount(accountNumber);
        Assertions.assertEquals("John", account.getAccountName());
    }

    @Test
    public void testThatBankCanRemoveAnAccount() {
        Bank bank = new Bank("Access Bank");

        Account account = bank.registerCustomer("Williams", "1234");

        String accountNumber = account.getAccountNumber();

        bank.removeAccount(accountNumber, "1234");

        Assertions.assertEquals(0, bank.getNumberOfAccounts());
        Assertions.assertNull(bank.findAccount(accountNumber));
    }

    @Test
    public void testThatTwoAccountsHaveDifferentAccountNumbers() {
        Bank bank = new Bank("Access Bank");

        bank.registerCustomer("Williams", "1234");
        bank.registerCustomer("John", "5678");

        String firstAccount = bank.getAccountNumber(0);
        String secondAccount = bank.getAccountNumber(1);

        Assertions.assertNotEquals(firstAccount, secondAccount);
    }

    @Test
    public void testThatBankDoesNotCreateAccountWithInvalidPin() {
        Bank bank = new Bank("Access Bank");

        try {
            bank.registerCustomer("Williams", "123");

        } catch (IllegalArgumentException e) {
            Assertions.assertEquals(0, bank.getNumberOfAccounts());
            return;
        }
        Assertions.fail("Expected an exception for invalid PIN");
    }
}
