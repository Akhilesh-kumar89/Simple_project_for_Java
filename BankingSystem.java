import java.util.*;

class BankAccount {
    private String name;
    private String accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String name, String accountNumber, double initialBalance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // Deposit Money
    public void deposit(double amount) {
        balance += amount;
        System.out.println("₹" + amount + " deposited successfully!");
    }

    // Withdraw Money
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully!");
        }
    }

    // Transfer Money to another account
    public void transfer(BankAccount receiver, double amount) {
        if (amount > balance) {
            System.out.println("Transfer failed! Insufficient balance.");
        } else {
            this.balance -= amount;
            receiver.balance += amount;
            System.out.println("₹" + amount + " transferred successfully to " + receiver.name);
        }
    }

    // Display Account Details
    public void showDetails() {
        System.out.println("------ Account Details ------");
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: ₹" + balance);
        System.out.println("-----------------------------");
    }
}

public class BankingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating two accounts
        BankAccount acc1 = new BankAccount("Akhilesh", "ACC001", 5000);
        BankAccount acc2 = new BankAccount("Rahul", "ACC002", 3000);

        int choice;
        do {
            System.out.println("\n===== Simple Banking System =====");
            System.out.println("1. Show Account 1 Details");
            System.out.println("2. Show Account 2 Details");
            System.out.println("3. Transfer Money (Acc1 → Acc2)");
            System.out.println("4. Transfer Money (Acc2 → Acc1)");
            System.out.println("5. Deposit into Acc1");
            System.out.println("6. Withdraw from Acc1");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    acc1.showDetails();
                    break;
                case 2:
                    acc2.showDetails();
                    break;
                case 3:
                    System.out.print("Enter amount to transfer: ");
                    acc1.transfer(acc2, sc.nextDouble());
                    break;
                case 4:
                    System.out.print("Enter amount to transfer: ");
                    acc2.transfer(acc1, sc.nextDouble());
                    break;
                case 5:
                    System.out.print("Enter deposit amount: ");
                    acc1.deposit(sc.nextDouble());
                    break;
                case 6:
                    System.out.print("Enter withdraw amount: ");
                    acc1.withdraw(sc.nextDouble());
                    break;
                case 7:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }
}
