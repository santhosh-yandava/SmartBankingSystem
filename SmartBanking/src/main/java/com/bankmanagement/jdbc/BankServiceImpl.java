package com.bankmanagement.jdbc;

import java.sql.*;
import java.util.Random;
import java.util.Scanner;

public class BankServiceImpl implements BankService {

    Scanner sc = new Scanner(System.in);

    @Override
    public void createAccount() 
    {
        Connection con = DatabaseConnection.getConnection();
        try 
        {
            System.out.println("Enter account holder name:");
            String name = sc.next();
            System.out.println("Enter branch:");
            String branch = sc.next();
            System.out.println("Enter mobile number:");
            long mobile = sc.nextLong();
            int accNo = generateAccountNumber();

            String sql = "INSERT INTO accounts(account_number, account_holder_name, mobile_number, branch,balance) VALUES (?, ?, ?, ?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accNo);
            ps.setString(2, name);
            ps.setLong(3, mobile);
            ps.setString(4, branch);
            ps.setDouble(5, 0.0);
            ps.executeUpdate();

            System.out.println("Account created successfully. Account Number: " + accNo);
        } 
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @Override
    public void depositMoney() 
    {
        Connection con = DatabaseConnection.getConnection();
        try 
        {
            System.out.println("Enter account number:");
            int accNo = sc.nextInt();
            System.out.println("Enter deposit amount:");
            double amount = sc.nextDouble();

            String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, accNo);
            int rows = ps.executeUpdate();

            if (rows > 0)
            {
                System.out.println("Amount deposited successfully");
            }
            else
            {
                System.out.println("Account not found");
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @Override
    public void withdrawMoney() 
    {
        Connection con = DatabaseConnection.getConnection();
        try {
            System.out.println("Enter account number:");
            int accNo = sc.nextInt();
            System.out.println("Enter withdraw amount:");
            double amount = sc.nextDouble();

            String check = "SELECT balance FROM accounts WHERE account_number=?";
            PreparedStatement ps1 = con.prepareStatement(check);
            ps1.setInt(1, accNo);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) 
            {
                double balance = rs.getDouble("balance");
                if (balance >= amount) {
                    String sql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
                    PreparedStatement ps2 = con.prepareStatement(sql);
                    ps2.setDouble(1, amount);
                    ps2.setInt(2, accNo);
                    ps2.executeUpdate();
                    System.out.println("Withdraw successful!");
                } 
                else 
                {
                    System.out.println("Insufficient balance!");
                }
            } else {
                System.out.println("Account not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void checkBalance() 
    {
        Connection con = DatabaseConnection.getConnection();
        try 
        {
            System.out.println("Enter account number:");
            int accNo = sc.nextInt();
            String sql = "SELECT balance FROM accounts WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) 
            {
                System.out.println("Current Balance: " + rs.getDouble("balance"));
            } 
            else 
            {
                System.out.println("Account not found!");
            }
        } 
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @Override
    public void displayAccountDetails() 
    {
        Connection con = DatabaseConnection.getConnection();
        try 
        {
            System.out.println("Enter account number:");
            int accNo = sc.nextInt();
            String sql = "SELECT * FROM accounts WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
            {
                System.out.println("\n--- Account Details ---");
                System.out.println("Holder Name: " + rs.getString("account_holder_name"));
                System.out.println("Account Number: " + rs.getInt("account_number"));
                System.out.println("Mobile: " + rs.getLong("mobile_number"));
                System.out.println("Branch: " + rs.getString("branch"));
                System.out.println("Balance: " + rs.getDouble("balance"));
            }
            else
            {
                System.out.println("Account not found!");
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    private int generateAccountNumber() 
    {
        Random rand = new Random();
        return rand.nextInt(900000) + 100000;
    }

	@Override
	public void login() throws InterruptedException
	{
		Connection con = DatabaseConnection.getConnection();
	    try
	    {
	        System.out.println("Enter your registered mobile number:");
	        long mobile = sc.nextLong();
	        
	        String sql = "SELECT * FROM accounts WHERE mobile_number = ?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setLong(1, mobile);
	        ResultSet rs = ps.executeQuery();
	        
	        if (rs.next())
	        {
	            int otp = new Random().nextInt(9000) + 1000;
	            System.out.println("OTP sent to your mobile.");
	            System.out.println(" Your OTP:- " + otp + "]");
	            
	            System.out.println("Enter received OTP:");
	            int userOtp = sc.nextInt();
	            
	            if (userOtp == otp)
	            {
	                System.out.println("Login successful! Welcome, " + rs.getString("account_holder_name"));
	            }
	            else 
	            {
	                System.out.println("Invalid OTP! Login failed.");
	            }
	        } 
	        else
	        {
	            System.out.println(" Mobile number not registered!");
	        }
	        rs.close();
	        ps.close();
	        con.close();
	    }
	    catch (Exception e) 
	    {
	        e.printStackTrace();
	    }
	}
}

