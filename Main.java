import java.util.Scanner;

class Account {
    private String name;
    private int pin;
    private double balance;
    private final double minimumBalance = 500.0;

    private String t1 = "No transaction";
    private String t2 = "No transaction";
    private String t3 = "No transaction";
    private String t4 = "No transaction";
    private String t5 = "No transaction";

    public Account(String name, int pin, double balance) {
        this.name = name;
        this.pin = pin;
        this.balance = balance;
        addTransaction("Account created with Rs. " + balance);
    }

    public String getName() {
        return name;
    }

    public boolean login(String enteredName, int enteredPin) {
        return name.equals(enteredName) && pin == enteredPin;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            addTransaction("Deposited Rs. " + amount);
            System.out.println("Deposit successful.");
            System.out.println("Updated Balance: Rs. " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if ((balance - amount) < minimumBalance) {
            System.out.println("Withdrawal denied.");
            System.out.println("Minimum balance of Rs. " + minimumBalance + " must be maintained.");
        } else {
            balance -= amount;
            addTransaction("Withdrawn Rs. " + amount);
            System.out.println("Please collect your cash.");
            System.out.println("Remaining Balance: Rs. " + balance);
        }
    }

    public void fastCash(int option) {
        switch (option) {
            case 1:
                withdraw(100);
                break;
            case 2:
                withdraw(500);
                break;
            case 3:
                withdraw(1000);
                break;
            case 4:
                withdraw(2000);
                break;
            default:
                System.out.println("Invalid fast cash option.");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: Rs. " + balance);
        System.out.println("Minimum Balance to Maintain: Rs. " + minimumBalance);
    }

    public void changePin(int oldPin, int newPin) {
        if (pin == oldPin) {
            pin = newPin;
            addTransaction("PIN changed successfully");
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println("Incorrect old PIN.");
        }
    }

    public void miniStatement() {
        System.out.println("\n===== MINI STATEMENT =====");
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);
        System.out.println(t4);
        System.out.println(t5);
        System.out.println("Available Balance: Rs. " + balance);
    }

    private void addTransaction(String transaction) {
        t1 = t2;
        t2 = t3;
        t3 = t4;
        t4 = t5;
        t5 = transaction;
    }
}

class ATM {
    private Account account;
    private Scanner sc = new Scanner(System.in);

    public void createAccount() {
        System.out.println("\n===== CREATE ACCOUNT =====");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Set 4-digit PIN: ");
        int pin = sc.nextInt();

        System.out.print("Enter initial deposit (minimum Rs. 500): ");
        double balance = sc.nextDouble();
        sc.nextLine();

        if (balance < 500) {
            System.out.println("Account cannot be created. Minimum opening balance is Rs. 500.");
        } else {
            account = new Account(name, pin, balance);
            System.out.println("Account created successfully.");
        }
    }

    public boolean loginAccount() {
        if (account == null) {
            System.out.println("No account found. Please create an account first.");
            return false;
        }

        System.out.println("\n===== LOGIN =====");
        System.out.print("Enter your name: ");
        String enteredName = sc.nextLine();

        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();
        sc.nextLine();

        if (account.login(enteredName, enteredPin)) {
            System.out.println("Login successful. Welcome, " + account.getName());
            return true;
        } else {
            System.out.println("Invalid name or PIN.");
            return false;
        }
    }

    public void atmMenu() {
        int choice;
        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Fast Cash");
            System.out.println("4. Balance Enquiry");
            System.out.println("5. Mini Statement");
            System.out.println("6. PIN Change");
            System.out.println("7. Logout");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 3:
                    System.out.println("1. Rs.100");
                    System.out.println("2. Rs.500");
                    System.out.println("3. Rs.1000");
                    System.out.println("4. Rs.2000");
                    System.out.print("Choose fast cash option: ");
                    int fastChoice = sc.nextInt();
                    account.fastCash(fastChoice);
                    break;

                case 4:
                    account.checkBalance();
                    break;

                case 5:
                    account.miniStatement();
                    break;

                case 6:
                    System.out.print("Enter old PIN: ");
                    int oldPin = sc.nextInt();
                    System.out.print("Enter new PIN: ");
                    int newPin = sc.nextInt();
                    account.changePin(oldPin, newPin);
                    break;

                case 7:
                    System.out.println("Logged out successfully.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    public void start() {
        int mainChoice;
        do {
            System.out.println("\n===== ATM SIMULATOR SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            mainChoice = sc.nextInt();
            sc.nextLine();

            switch (mainChoice) {
                case 1:
                    createAccount();
                    break;

                case 2:
                    if (loginAccount()) {
                        atmMenu();
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using ATM Simulator.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (mainChoice != 3);
    }
}

public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.start();
    }
}