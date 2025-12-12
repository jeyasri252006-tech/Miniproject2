package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Task3 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/librarydb"; // your DB name
        String user = "root";
        String pass = ""; // your MySQL password

        try {
            // Step 1: Connect to MySQL
            Connection con = DriverManager.getConnection(url, user, pass);

            // Step 2: Create statement
            Statement st = con.createStatement();

            // Step 3: Execute query
            ResultSet rs = st.executeQuery("SELECT * FROM Books");

            // Step 4: Print table rows
            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                int isIssued = rs.getInt("isIssued");

                System.out.println(id + " | " + title + " | " + author + " | Issued: " + isIssued);
            }

            // Step 5: Close
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

	
