package JDBC;

import java.sql.*;
import java.util.*;

public class Task2 {

    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bankdb", "root", ""
        );

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                // CHECK BALANCE
                case 1:
                    System.out.print("Enter Account No: ");
                    int acc1 = sc.nextInt();

                    PreparedStatement balStmt = con.prepareStatement(
                            "SELECT holderName, balance FROM bankaccount WHERE accountNumber = ?"
                    );
                    balStmt.setInt(1, acc1);

                    ResultSet rs1 = balStmt.executeQuery();
                    if (rs1.next()) {
                        System.out.println("Name: " + rs1.getString("holderName"));
                        System.out.println("Balance: ₹" + rs1.getDouble("balance"));
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                // DEPOSIT
                case 2:
                    System.out.print("Enter Account No: ");
                    int acc2 = sc.nextInt();

                    System.out.print("Enter Amount to Deposit: ");
                    double amountD = sc.nextDouble();

                    PreparedStatement depStmt = con.prepareStatement(
                            "UPDATE bankaccount SET balance = balance + ? WHERE accountNumber = ?"
                    );
                    depStmt.setDouble(1, amountD);
                    depStmt.setInt(2, acc2);

                    int rowsD = depStmt.executeUpdate();

                    if (rowsD > 0) {
                        System.out.println("Deposit Successful!");

                        PreparedStatement t1 = con.prepareStatement(
                                "INSERT INTO transactions (accountNumber, transactionType, amount) VALUES (?, ?, ?)"
                        );
                        t1.setInt(1, acc2);
                        t1.setString(2, "Deposit");
                        t1.setDouble(3, amountD);
                        t1.executeUpdate();

                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                // WITHDRAW
                case 3:
                    System.out.print("Enter Account No: ");
                    int acc3 = sc.nextInt();

                    System.out.print("Enter Amount to Withdraw: ");
                    double amountW = sc.nextDouble();

                    PreparedStatement balCheck = con.prepareStatement(
                            "SELECT balance FROM bankaccount WHERE accountNumber = ?"
                    );
                    balCheck.setInt(1, acc3);
                    ResultSet balRs = balCheck.executeQuery();

                    if (balRs.next()) {

                        double bal = balRs.getDouble("balance");

                        if (bal >= amountW) {
                            PreparedStatement widStmt = con.prepareStatement(
                                    "UPDATE bankaccount SET balance = balance - ? WHERE accountNumber = ?"
                            );
                            widStmt.setDouble(1, amountW);
                            widStmt.setInt(2, acc3);
                            widStmt.executeUpdate();

                            System.out.println("Withdraw Successful!");

                            PreparedStatement t2 = con.prepareStatement(
                                    "INSERT INTO transactions (accountNumber, transactionType, amount) VALUES (?, ?, ?)"
                            );
                            t2.setInt(1, acc3);
                            t2.setString(2, "Withdraw");
                            t2.setDouble(3, amountW);
                            t2.executeUpdate();

                        } else {
                            System.out.println("Insufficient Balance!");
                        }

                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                // MINI STATEMENT
                case 4:
                    System.out.print("Enter Account No: ");
                    int acc4 = sc.nextInt();

                    PreparedStatement mini = con.prepareStatement(
                            "SELECT transactionType, amount, dateTime FROM transactions WHERE accountNumber = ? ORDER BY id DESC LIMIT 5"
                    );
                    mini.setInt(1, acc4);

                    ResultSet rsMini = mini.executeQuery();

                    System.out.println("\n--- MINI STATEMENT ---");
                    int count = 1;
                    while (rsMini.next()) {
                        System.out.println(count + ". " + rsMini.getString("transactionType") +
                                " ₹" + rsMini.getDouble("amount") +
                                " | " + rsMini.getString("dateTime"));
                        count++;
                    }
                    break;

                case 5:
                    System.out.println("Exiting ATM...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        con.close();
    }
}
