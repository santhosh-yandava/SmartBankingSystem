package com.bankmanagement.jdbc;

import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        BankService bank = new BankServiceImpl();

        while (true) 
        {
            System.out.println("\n=== BANK MANAGEMENT SYSTEM ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Details");
            System.out.println("6.Login");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice)
            {
                case 1 : bank.createAccount();
                break;
                case 2 : bank.depositMoney();
                break;
                case 3 : bank.withdrawMoney();
                break;
                case 4 : bank.checkBalance();
                break;
                case 5 : bank.displayAccountDetails();
                break;
                case 6 : bank.login();
                break;
                case 7 : 
                {
                    System.out.println("🙏 Thank you for using our service!");
                    System.exit(0);
                    break;
                }
                default : System.out.println("⚠️ Invalid choice, please try again!");
            }
        }
    }
}


