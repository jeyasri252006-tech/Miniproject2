package JDBC;


import java.sql.*;
public class Jdbc {
public static void main(String[] args) throws SQLException {
// step 1 register driver class

try {
Class.forName("com.mysql.cj.jdbc.Driver");
}
catch(Exception e){
System.out.println(e.toString());

}
// step 2 get the connection
Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/companydb","root","");

// step 3 create statement
Statement stmt = con.createStatement();
// step 4 execute query
ResultSet rs = stmt.executeQuery("select * from employees");
while(rs.next()) {
System.out.println(rs.getInt(1)+"\t" + rs.getString(2));
}
}

}