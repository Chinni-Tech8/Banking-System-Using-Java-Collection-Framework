import java.util.HashMap;
import java.util.Scanner;

class Account {
    int accountNumber;
    String holderName;
    double balance;

    Account(int accNo, String name, double bal) {
        accountNumber = accNo;
        holderName = name;
        balance = bal;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited successfully.");
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    void display() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class Bank {
    HashMap<Integer, Account> accounts = new HashMap<>();

    void addAccount(Account acc) {
        accounts.put(acc.accountNumber, acc);
        System.out.println("Account created successfully.");
    }

    Account findAccount(int accNo) {
        return accounts.get(accNo);
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        while (true) {
            System.out.println("----- BANKING SYSTEM -----");
            System.out.println("1.Create 2.Display 3.Deposit 4.Withdraw 5.Show All 6.Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    int accNo = sc.nextInt(); String name = sc.next();
                    double bal = sc.nextDouble();
                    bank.addAccount(new Account(accNo, name, bal));
                    break;
                case 2:
                    accNo = sc.nextInt();
                    Account a = bank.findAccount(accNo);
                    if (a != null) a.display();
                    else System.out.println("Account not found");
                    break;
                case 3:
                    accNo = sc.nextInt();
                    double amt = sc.nextDouble();
                    Account a1 = bank.findAccount(accNo);
                    if (a1 != null) a1.deposit(amt);
                    else System.out.println("Account not found");
                    break;
                case 4:
                    accNo = sc.nextInt();
                    amt = sc.nextDouble();
                    Account a2 = bank.findAccount(accNo);
                    if (a2 != null) a2.withdraw(amt);
                    else System.out.println("Account not found");
                    break;
                case 5:
                    for (Account x : bank.accounts.values()) x.display();
                    break;
                case 6:
                    sc.close(); System.out.println("Thank you!"); return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
  }
