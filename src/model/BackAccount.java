package model;

public class BackAccount {

    private String accountNumber;
    private double balance;

    public BackAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double balance) {
        if (balance > 0) {
            this.balance += balance;
        }
    }

    public void withdraw(double balance) {
        if (balance > 0 && this.balance - balance > 0) {
            this.balance -= balance;
        }
    }

    public double getBalance() {
        return balance;
    }
}
