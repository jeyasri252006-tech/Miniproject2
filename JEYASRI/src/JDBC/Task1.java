package JDBC;


import java.sql.*;
import java.util.Scanner;

public class Task1{
    public static void main(String[] args) throws Exception {

        // Step 1: Register Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Step 2: Create Connection
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/ schooldb", "root", "");

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n----- Student Management Menu -----");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

            case 1: // INSERT
                System.out.print("Enter Roll No: ");
                int roll = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();

                PreparedStatement insertStmt = con.prepareStatement(
                    "INSERT INTO  student(rollNo, name, age) VALUES (?, ?, ?)");
                insertStmt.setInt(1, roll);
                insertStmt.setString(2, name);
                insertStmt.setInt(3, age);

                insertStmt.executeUpdate();
                System.out.println(" Student Added Successfully!");
                break;

            case 2: // VIEW
                Statement viewStmt = con.createStatement();
                ResultSet rs = viewStmt.executeQuery("SELECT * FROM student1");

                System.out.println("\n--- List of Students ---");
                while (rs.next()) {
                    System.out.println("Roll No: " + rs.getInt("rollNo") +
                                       ", Name: " + rs.getString("name") +
                                       ", Age: " + rs.getInt("age"));
                }
                break;

            case 3: // SEARCH
                System.out.print("Enter Roll No to Search: ");
                int searchRoll = sc.nextInt();

                PreparedStatement searchStmt = con.prepareStatement(
                    "SELECT * FROM student WHERE rollNo = ?");
                searchStmt.setInt(1, searchRoll);

                ResultSet srs = searchStmt.executeQuery();

                if (srs.next()) {
                    System.out.println("Student Found:");
                    System.out.println("Roll No: " + srs.getInt("rollNo") +
                                       ", Name: " + srs.getString("name") +
                                       ", Age: " + srs.getInt("age"));
                } else {
                    System.out.println(" No Student Found with that Roll No.");
                }
                break;

            case 4: // DELETE
                System.out.print("Enter Roll No to Delete: ");
                int delRoll = sc.nextInt();

                PreparedStatement deleteStmt = con.prepareStatement(
                    "DELETE FROM student WHERE rollNo = ?");
                deleteStmt.setInt(1, delRoll);

                int deleted = deleteStmt.executeUpdate();
                if (deleted > 0)
                    System.out.println(" Student Deleted Successfully!");
                else
                    System.out.println(" Roll No Not Found.");
                break;

            case 5:
                System.out.println(" Exiting...");
                break;

            default:
                System.out.println(" Invalid Choice! Try again.");
            }

        } while (choice != 5);

        con.close();
        sc.close();
    }
}