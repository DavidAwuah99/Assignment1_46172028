public class BankAccount {
    public BankAccount() {
    }

    public enum AccountType {
        CURRENT,
        SAVINGS
    }

    // Account Constants
    private static final double CURRENT_ACCT_MIN_BALANCE = 30.00;   // In Ghana Cedis
    private static final double SAVINGS_ACCT_MIN_BALANCE = 30.00;
    private static final int SAVINGS_WITHDRAWAL_LIMIT = 2;
    private static final double SAVINGS_ACCT_INTEREST_RATE = 0.0625;
    private static final double CURRENT_ACCT_MAINTENANCE_FEE = 10.00;

    // Data Fields
    private AccountType acctType;
    private String acctID;
    private double balance;
    private int numWithdrawals;
    private boolean inTheRed;
    private double interestRate;
    private double maintenanceFee;
    private int withdrawalLimit;
    private double openingBalance;


    // Constructors Definitions
    public BankAccount(AccountType acctType, String acctID) {
        this.acctType = acctType;
        this.acctID = acctID;
        this.balance = 0;
        this.numWithdrawals = 0;

        if (acctType == AccountType.CURRENT) {
            this.interestRate = 0;
            this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
        } else if (acctType == AccountType.SAVINGS) {
            this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
            this.maintenanceFee = 0;
        }

        if (acctType == AccountType.CURRENT) {
            this.inTheRed = (balance < CURRENT_ACCT_MIN_BALANCE);
        } else {
            this.inTheRed = (balance < SAVINGS_ACCT_MIN_BALANCE);
        }
    }

    public BankAccount(AccountType acctType, String acctID, double openingBalance) {
        this(acctType, acctID);
        this.balance = openingBalance;
    }



    // Methods Definition

    // Method to set withdrawal limits for Current and Savings Accounts
    public void setWithdrawalLimit() {
        if (acctType == AccountType.CURRENT) {
            this.withdrawalLimit = -1;
        } else if (acctType == AccountType.SAVINGS) {
            this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
        }
    }


    public double getBalance() {
        return balance;
    }

    public AccountType getAcctType() {
        return acctType;
    }

    public String getAcctID() {
        return acctID;
    }

    double minBalance;

    public double getMinBalance() {
        if (acctType == AccountType.CURRENT) {
            minBalance = CURRENT_ACCT_MIN_BALANCE;
        }  else if (acctType == AccountType.SAVINGS) {
            minBalance = SAVINGS_ACCT_MIN_BALANCE;
        }
        return minBalance;
    }


    double amount;
    boolean withdrawalStatus;


    public boolean withdraw(double amount) {
        double transaction = balance - amount;
        if (acctType == AccountType.CURRENT) {
            if (balance >= amount && !inTheRed) {
                balance = transaction;
                withdrawalStatus = true;
                System.out.println("Withdrawal Status: Transaction Successful");
            } else if (balance - amount < CURRENT_ACCT_MIN_BALANCE || balance < amount) {
                System.out.println("Withdrawal Status: Sorry, this transaction could not be completed. Insufficient funds.");
                withdrawalStatus = false;
            }
            else if (inTheRed) {
                System.out.println("Withdrawal Status: Sorry, this transaction could not be completed. This account is in the red.");
                withdrawalStatus = false;
            }

        } else if (acctType == AccountType.SAVINGS) {
            if (balance >= amount && !inTheRed) {
                balance = transaction;
                withdrawalStatus = true;
                System.out.println("Withdrawal Status: Transaction Successful");
            } else if (balance - amount < SAVINGS_ACCT_MIN_BALANCE || balance < amount) {
                System.out.println("Withdrawal Status: Sorry, this transaction could not be completed. Insufficient funds.");
                withdrawalStatus = false;
            }
            else if (inTheRed) {
                System.out.println("Withdrawal Status: Sorry, this transaction could not be completed. This account is in the red.");
                withdrawalStatus = false;
            }
            numWithdrawals++;

            if (numWithdrawals >= withdrawalLimit) {
                System.out.println("You have reached your maximum number of withdrawals.");
            }
        }


        return withdrawalStatus;
    }

    public void deposit(double amount) {
        balance += amount;

        if (acctType == AccountType.CURRENT) {
            inTheRed = (balance < CURRENT_ACCT_MIN_BALANCE);
        } else {
            inTheRed = (balance < SAVINGS_ACCT_MIN_BALANCE);
        }
    }

    public void performMonthlyMaintenance() {
        if(acctType == AccountType.CURRENT) {
            interestRate = 0;
            maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
            balance -= CURRENT_ACCT_MAINTENANCE_FEE;
            if (balance < CURRENT_ACCT_MIN_BALANCE) {
                inTheRed = true;
                System.out.println("WARNING: This account is in the red.");
            } else{
                inTheRed = false;
            }

            System.out.println("Maintenance fee: " + maintenanceFee);
            System.out.println("Updated balance: " + balance);
            numWithdrawals = 0;


        }  else if (acctType == AccountType.SAVINGS) {
            interestRate = SAVINGS_ACCT_INTEREST_RATE;
            double interest = (interestRate / 12) * balance;
            balance += interest;
            numWithdrawals = 0;

            if (balance < SAVINGS_ACCT_MIN_BALANCE) {
                inTheRed = true;
                System.out.println("WARNING: This account is in the red.");
            } else {
                inTheRed = false;
            }

            System.out.printf("Earned interest: %.2f", interest);
            System.out.println();
            System.out.printf("Updated balance: %.2f", balance);
        }
    }

    boolean transferStatus;


    public boolean transfer(boolean transferTo, BankAccount otherAccount, double amount) {
        if (transferTo) {
            if (this.withdraw(amount)) {
                otherAccount.deposit(amount);
                return true;
            } else {
                return false;
            }
        } else {
            if (otherAccount.withdraw(amount)) {
                this.deposit(amount);
                return true;
            } else  {
                return false;
            }
        }
    }
}

