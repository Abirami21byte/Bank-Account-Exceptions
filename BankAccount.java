import java.util.ArrayList;
import java.util.Scanner;

class InsufficientFundsException extends Exception {
    InsufficientFundsException(String message) {
        super(message);
    }
}

public class BankAccount {

    double balance;
    ArrayList<String> transactions = new ArrayList<>();

    BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        balance += amount;
        transactions.add("Deposited: " + amount);
        System.out.println("Deposit successful");
    }

    void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds!");
        }

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        balance -= amount;
        transactions.add("Withdrawn: " + amount);
        System.out.println("Withdrawal successful");
    }

    void showBalance() {
        System.out.println("Balance: " + balance);
    }

    void showTransactions() {
        System.out.println("Transaction History:");
        for (String t : transactions) {
            System.out.println(t);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(1000);

        while (true) {
            System.out.println("\n1.Deposit  2.Withdraw  3.Balance  4.Transactions  5.Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter amount: ");
                        account.deposit(sc.nextDouble());
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        account.withdraw(sc.nextDouble());
                        break;

                    case 3:
                        account.showBalance();
                        break;

                    case 4:
                        account.showTransactions();
                        break;

                    case 5:
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice");
                }
            } catch (InsufficientFundsException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
