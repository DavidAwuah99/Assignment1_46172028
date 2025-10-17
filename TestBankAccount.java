
public class TestBankAccount {
    public static void main (String[] args) {
        BankAccount account1 = new BankAccount(BankAccount.AccountType.CURRENT, "2800911234567");
        BankAccount account2 = new BankAccount(BankAccount.AccountType.SAVINGS, "2800453213455", 600.00);

        // Setting withdrawal limits
        account1.setWithdrawalLimit();
        account2.setWithdrawalLimit();

        // Getting balances
        double balance1 = account1.getBalance();
        double balance2 = account2.getBalance();
        System.out.println("Balance for Account 1: " + balance1);
        System.out.println("Balance for Account 2: " + balance2);
        System.out.println();

        // Getting Account Types
        BankAccount.AccountType acctType1 = account1.getAcctType();
        BankAccount.AccountType acctType2 = account2.getAcctType();
        System.out.println("Account Type for Account 1: " + acctType1);
        System.out.println("Account Type for Account 2: " + acctType2);
        System.out.println();

        // Getting Account ID's
        String ID1 = account1.getAcctID();
        String ID2 = account2.getAcctID();
        System.out.println("Account ID for Account 1: " + ID1);
        System.out.println("Account ID for Account 2: " + ID2);
        System.out.println();

        // Getting Minimum Balance on Account
        double minBalance1 = account1.getMinBalance();
        double minBalance2 = account2.getMinBalance();
        System.out.println("Minimum balance for Account 1: " + minBalance1);
        System.out.println("Minimum balance for Account 2: " + minBalance2);
        System.out.println();

        // Depositing money
        account1.deposit(250);
        account2.deposit(460);

        // Testing Getting Account Balance after Deposit
        double newBalance3 = account1.getBalance();
        double newBalance4 = account2.getBalance();
        System.out.println("New balance after deposit for Account 1: " + newBalance3);
        System.out.println("New balance after deposit for Account 2: " + newBalance4);
        System.out.println();


        //Withdrawing money
        account1.withdraw(230);
        account2.withdraw(200);

        // Testing Getting Account Balance after Withdrawal
        double newBalance1 = account1.getBalance();
        double newBalance2 = account2.getBalance();
        System.out.println("New balance for Account 1 after withdrawal: " + newBalance1);
        System.out.println("New balance for Account 2 after withdrawal: " + newBalance2);
        System.out.println();

        // Performing monthly maintenance
        System.out.println("Maintenance for Account 1");
        account1.performMonthlyMaintenance();
        System.out.println();
        System.out.println("Maintenance for Account 2");
        account2.performMonthlyMaintenance();
        System.out.println();
        System.out.println();


        // Transferring Money from Bank to Bank
        BankAccount account3 = new BankAccount(BankAccount.AccountType.CURRENT, "10006543213455");
        boolean transfer = account1.transfer(true, account3, 70);
        System.out.println("Transfer Status: " + transfer);

        System.out.println("New balance after transfer for Account 1: " + account1.getBalance());
        System.out.println("New balance after transfer for Account 3: " + account3.getBalance());
    }
}


