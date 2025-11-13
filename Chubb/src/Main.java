import java.util.*;
import java.util.stream.*;

class Account {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    public Account(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber=" + accountNumber +
                ", accountHolder='" + accountHolder + '\'' +
                ", balance=" + balance +
                '}';
    }
}

public class Main {
    public static void main(String[] args) {
        List<Account> accounts = Arrays.asList(
                new Account(101, "Alice", 5000.0),
                new Account(102, "Bob", 3000.0),
                new Account(103, "Charlie", 7000.0),
                new Account(104, "David", 2000.0)
        );

        System.out.println("Sorted by Account Number:");
        List<Account> sortedByAccountNumber = accounts.stream()
                .sorted(Comparator.comparingInt(Account::getAccountNumber))
                .collect(Collectors.toList());
        sortedByAccountNumber.forEach(System.out::println);

        System.out.println("\nSorted by Balance (Descending):");
        List<Account> sortedByBalanceDesc = accounts.stream()
                .sorted(Comparator.comparingDouble(Account::getBalance).reversed())
                .collect(Collectors.toList());
        sortedByBalanceDesc.forEach(System.out::println);

        System.out.println("\nSorted by Account Holder Name:");
        List<Account> sortedByName = accounts.stream()
                .sorted(Comparator.comparing(Account::getAccountHolder))
                .collect(Collectors.toList());
        sortedByName.forEach(System.out::println);
    }
}