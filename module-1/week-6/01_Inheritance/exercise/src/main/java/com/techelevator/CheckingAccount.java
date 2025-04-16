package com.techelevator;

public class CheckingAccount extends BankAccount {
    public CheckingAccount(String accountHolderName, String accountNumber) {
        super(accountHolderName, accountNumber);
    }
    public CheckingAccount (String accountHolderName, String accountNumber, int balance) {
        super(accountHolderName, accountNumber, balance);
    }
    @Override
    public int withdraw(int amountToWithdraw) {
       /* if (amountToWithdraw <= 0) {
            return getBalance();
        }*/
        int remainingBalance = getBalance() - amountToWithdraw;
        if (remainingBalance >= 0) {
            return super.withdraw(amountToWithdraw);
        } else if (remainingBalance >= -99) {
            super.withdraw(amountToWithdraw);
            super.withdraw(10);
            return getBalance();
        } else {
            return getBalance();
        }
    }
}
