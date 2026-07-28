import java.util.ArrayList;
import java.util.Scanner;

// ======================
// ABSTRACT Account CLASS
// ======================
abstract class Account {

    private String accountNumber;
    private String accountHolder;
    protected double balance;

    // Transaction History
    protected ArrayList<String> transactionHistory = new ArrayList<>();

    public Account(String accountNumber, String accountHolder, double initialBalance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;

        transactionHistory.add("Account created with initial balance ₹" + initialBalance);
    }

    // Getters

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit

    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        balance += amount;

        transactionHistory.add("Deposited ₹" + amount);

        System.out.println("Successfully deposited ₹" + amount);
    }

    // Abstract Withdraw Method
    public abstract boolean withdraw(double amount);

    // Display Account Details

    public void displayAccountInfo() {

        System.out.println("\n========= Account Details =========");
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Current Balance: ₹" + balance);
    }

    // Display Transaction History

    public void showTransactionHistory() {

        System.out.println("\n====== Transaction History ======");

        if (transactionHistory.isEmpty()) {

            System.out.println("No transactions available.");

        } else {

            for (String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
    }

}


// ======================
// SAVINGS ACCOUNT
// ======================

class SavingsAccount extends Account {

    private static final double MINIMUM_BALANCE = 1000.0;

    public SavingsAccount(String accountNumber,
                          String accountHolder,
                          double initialBalance) {

        super(accountNumber, accountHolder, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid withdrawal amount!");
            return false;
        }

        if (balance - amount < MINIMUM_BALANCE) {

            System.out.println("Transaction Denied!");
            System.out.println("Savings Account must maintain minimum balance of ₹1000.");

            return false;
        }

        balance -= amount;

        transactionHistory.add("Withdrawn ₹" + amount);

        System.out.println("Successfully withdrew ₹" + amount);

        return true;
    }

}



// ======================
// CURRENT ACCOUNT
// ======================

class CurrentAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 5000.0;

    public CurrentAccount(String accountNumber,
                          String accountHolder,
                          double initialBalance) {

        super(accountNumber, accountHolder, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid withdrawal amount!");
            return false;
        }

        if (balance - amount < -OVERDRAFT_LIMIT) {

            System.out.println("Withdrawal denied!");
            System.out.println("Overdraft limit of ₹5000 exceeded.");

            return false;
        }

        balance -= amount;

        transactionHistory.add("Withdrawn ₹" + amount);

        System.out.println("Successfully withdrew ₹" + amount);

        return true;
    }

}
// ======================
// MAIN CLASS
// ======================

public class BankSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Account> accounts = new ArrayList<>();

        // Demo Accounts
        accounts.add(new SavingsAccount("SAV101", "Piya Biswas", 5000));
        accounts.add(new CurrentAccount("CUR101", "Alex Jones", 3000));

        System.out.println("=======================================");
        System.out.println("     Welcome to Campus Bank System");
        System.out.println("=======================================");

        while (true) {

            System.out.println("\n============== MENU ==============");
            System.out.println("1. Create Account");
            System.out.println("2. View Account Details");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            // Exit
            if (choice == 6) {

                System.out.println("\nThank you for using Campus Bank System!");
                break;
            }

            // =====================================
            // CREATE ACCOUNT
            // =====================================

            if (choice == 1) {

                System.out.println("\nSelect Account Type");
                System.out.println("1. Savings Account");
                System.out.println("2. Current Account");

                System.out.print("Enter choice: ");
                int accountType = scanner.nextInt();

                System.out.print("Enter Account Number: ");
                String accNo = scanner.next();

                // Duplicate Check

                boolean exists = false;

                for (Account acc : accounts) {

                    if (acc.getAccountNumber().equalsIgnoreCase(accNo)) {

                        exists = true;
                        break;
                    }
                }

                if (exists) {

                    System.out.println("Account already exists!");
                    continue;
                }

                scanner.nextLine();

                System.out.print("Enter Account Holder Name: ");
                String holder = scanner.nextLine();

                System.out.print("Enter Initial Deposit: ₹");
                double balance = scanner.nextDouble();

                Account newAccount;

                if (accountType == 1) {

                    if (balance < 1000) {

                        System.out.println("Savings Account requires minimum balance of ₹1000.");
                        continue;
                    }

                    newAccount = new SavingsAccount(accNo, holder, balance);

                } else if (accountType == 2) {

                    newAccount = new CurrentAccount(accNo, holder, balance);

                } else {

                    System.out.println("Invalid Account Type!");
                    continue;
                }

                accounts.add(newAccount);

                System.out.println("\nAccount Created Successfully!");

                newAccount.displayAccountInfo();

                continue;

            }

            // =====================================
            // SEARCH ACCOUNT
            // =====================================

            System.out.print("Enter Account Number: ");

            String accountNumber = scanner.next();

            Account activeAccount = null;

            for (Account acc : accounts) {

                if (acc.getAccountNumber().equalsIgnoreCase(accountNumber)) {

                    activeAccount = acc;
                    break;
                }

            }

            if (activeAccount == null) {

                System.out.println("Account Not Found!");
                continue;
            }

            // =====================================
            // MENU OPERATIONS
            // =====================================

            switch (choice) {

                case 2:

                    activeAccount.displayAccountInfo();

                    break;

                case 3:

                    System.out.print("Enter Deposit Amount: ₹");

                    double deposit = scanner.nextDouble();

                    activeAccount.deposit(deposit);

                    break;

                case 4:

                    System.out.print("Enter Withdrawal Amount: ₹");

                    double withdraw = scanner.nextDouble();

                    activeAccount.withdraw(withdraw);

                    break;

                case 5:

                    activeAccount.showTransactionHistory();

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        }

        scanner.close();

    }

}