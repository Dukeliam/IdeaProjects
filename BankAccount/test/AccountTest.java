import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AccountTest {

    @Test
    public void testThatAccountHasAnAccountName() {
        Account account = new Account("Williams", "1234");

        Assertions.assertEquals("Williams", account.getAccountName());
    }

    @Test
    public void testThatAccountNumberIsGenerated() {
        Account account = new Account("Williams", "1234");

        String accountNumber = account.getAccountNumber();

        Assertions.assertNotNull(accountNumber);
        Assertions.assertEquals(10, accountNumber.length());
    }

    @Test
    public void testThatPInIsCorrect() {
        Account account = new Account("Williams", "1234");
        Assertions.assertTrue(account.verifyPin("1234"));
    }

    @Test
    public void testThatIncorrectPinIsRejected() {
        Account account = new Account("Williams", "1234");
        Assertions.assertFalse(account.verifyPin("4536"));
    }

    @Test
    public void testThatWithdrawalRequireCorrectPin() {
        Account account = new Account("Williams", "1234");

        account.deposit(8_000);
        account.withdraw(3_000, "5654");
        Assertions.assertEquals(8_000, account.getBalance());
    }

    @Test
    public void testThatNegativeDepositIsRejected() {
        Account account = new Account("Williams", "1234");

        account.deposit(-5000);

        Assertions.assertEquals(0, account.getBalance());
    }


    @Test
    public void testThatFourDigitPinIsValid() {
        Account account = new Account("Williams", "1234");

        Assertions.assertTrue(account.isValidPin("1234"));
    }

    @Test
    public void testThatThreeDigitPinIsInvalid() {
        Account account = new Account("Williams", "1234");

        Assertions.assertFalse(account.isValidPin("123"));
    }

    @Test
    public void testThatAccountCannotBeCreatedWithInvalidPin() {
        Account account = null;

        try {
            account = new Account("Williams", "123");
            Assertions.fail("Expected IllegalArgumentException");

        } catch (IllegalArgumentException exception) {
            Assertions.assertNull(account);
        }
    }

    @Test
    public void testThatIncorrectPinIncreasesAttempts() {
        Account account = new Account("Williams", "1234");

        account.verifyPin("5678");

        Assertions.assertEquals(1, account.getFailedPinAttempts());
    }

    @Test
    public void testThatAccountCanDepositSuccessfully() {
        Account account = new Account("Williams", "1234");

        account.deposit(5000);

        Assertions.assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatAccountCanWithdrawSuccessfully() {
        Account account = new Account("Williams", "1234");

        account.deposit(8000);
        account.withdraw(3000, "1234");

        Assertions.assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatAccountLocksAfterThreeIncorrectAttempts() {
        Account account = new Account("Williams", "1234");

        account.verifyPin("5647");
        account.verifyPin("2345");
        account.verifyPin("7890");
        Assertions.assertTrue(account.isLocked());
    }

    @Test
    public void testThatLockedAccountCannotBeUnlockedWithCorrectPin() {
        Account account = new Account("Williams", "1234");

        account.verifyPin("5647");
        account.verifyPin("2345");
        account.verifyPin("7890");

        boolean result = account.verifyPin("1234");

        Assertions.assertFalse(result);
        Assertions.assertTrue(account.isLocked());
    }

    @Test
    public void testThatLockedAccountCanReceiveDeposit() {
        Account account = new Account("Williams", "1234");

        account.verifyPin("5678");
        account.verifyPin("5678");
        account.verifyPin("5678");

        account.deposit(5000);

        Assertions.assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatLockedAccountCannotWithdraw() {
        Account account = new Account("Williams", "1234");

        account.deposit(5000);

        account.verifyPin("5678");
        account.verifyPin("5678");
        account.verifyPin("5678");

        account.withdraw(2000, "1234");

        Assertions.assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatUserCanChangePin() {
        Account account = new Account("Williams", "1234");

        boolean result = account.changePin("1234", "2004");

        Assertions.assertTrue(result);
        Assertions.assertTrue(account.verifyPin("2004"));
    }

    @Test
    public void testThatUserCannotChangePinWithIncorrectOldPin() {
        Account account = new Account("Williams", "1234");

        boolean result = account.changePin("9999", "2004");

        Assertions.assertFalse(result);
        Assertions.assertFalse(account.verifyPin("2004"));
    }

    @Test
    public void testThatUserCannotChangePinToInvalidPin() {
        Account account = new Account("Williams", "1234");

        boolean result = account.changePin("1234", "123");

        Assertions.assertFalse(result);
        Assertions.assertFalse(account.verifyPin("123"));
    }

    @Test
    public void testThatNullPinIsInvalid() {
        Account account = new Account("Williams", "1234");

        Assertions.assertFalse(account.isValidPin(null));
    }


}