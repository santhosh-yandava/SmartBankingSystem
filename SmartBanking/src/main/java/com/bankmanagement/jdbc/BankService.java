package com.bankmanagement.jdbc;

public interface BankService
{
    void createAccount() throws InterruptedException;
    void depositMoney();
    void withdrawMoney();
    void checkBalance();
    void displayAccountDetails();
    void login() throws InterruptedException;
}

