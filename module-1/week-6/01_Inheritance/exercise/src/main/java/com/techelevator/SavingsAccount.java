package com.techelevator;

public class SavingsAccount extends BankAccount {
    public SavingsAccount(String accountHolderName, String accountNumber) {
        super(accountHolderName, accountNumber);
    }
    public SavingsAccount(String accountHolderName, String accountNumber, int balance) {
        super(accountHolderName, accountNumber, balance);
    }
    @Override
    public int withdraw(int amountToWithdraw) {
        if (amountToWithdraw <= 0) {
            return getBalance();
        }
        int remainingBalance = getBalance() - amountToWithdraw;
        if (remainingBalance < 150 && remainingBalance > 1) {
            super.withdraw(amountToWithdraw);
            super.withdraw(2);
            return getBalance();
        } else if (remainingBalance >= 150) {
            super.withdraw(amountToWithdraw);
            return getBalance();
        } else {
            return getBalance();
        }
    }
}
