
package com.bankmanagement.jdbc;

public class Account
{
    private String accountHolderName;
    private int accountNumber;
    private long mobileNumber;
    private String branch;
    private double balance;

    public Account(String accountHolderName, int accountNumber, long mobileNumber, String branch, double balance) 
    {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.mobileNumber = mobileNumber;
        this.branch = branch;
        this.balance = 0.0;
    }

    public String getAccountHolderName() 
    {
        return accountHolderName; 
    }
    public int getAccountNumber() 
    {
        return accountNumber; 
    }
    public long getMobileNumber() 
    {
        return mobileNumber; 
    }
    public String getBranch() 
    {
        return branch;
    }
    public double getBalance() 
    {
        return balance; 
    }
    @Override
    public String toString() 
    {  
        return "Account [Name=" + accountHolderName + ", Account Number=" + accountNumber +", Mobile=" + mobileNumber +", Branch=" + branch +", Balance=" + balance + "]";
    }
}

