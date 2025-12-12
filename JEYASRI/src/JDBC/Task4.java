package JDBC;


	import java.sql.*;
	import java.util.Scanner;

	public class Task4 {

	    static final String URL = "jdbc:mysql://localhost:3306/todo_app";
	    static final String USER = "root";
	    static final String PASS = "";

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        while (true) {
	            System.out.println("\n--- To-Do List ---");
	            System.out.println("1. Add Task");
	            System.out.println("2. Mark Task as Done");
	            System.out.println("3. Delete Task");
	            System.out.println("4. View All Tasks");
	            System.out.println("5. Exit");
	            System.out.print("Choose option: ");

	            int choice = sc.nextInt();
	            sc.nextLine();  // consume newline

	            switch (choice) {
	                case 1:
	                    addTask(sc);
	                    break;
	                case 2:
	                    markTaskDone(sc);
	                    break;
	                case 3:
	                    deleteTask(sc);
	                    break;
	                case 4:
	                    viewTasks();
	                    break;
	                case 5:
	                    System.out.println("Exiting program...");
	                    return;
	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }
	    }

	    // -------------------- Add Task --------------------
	    public static void addTask(Scanner sc) {
	        try {
	            Connection con = DriverManager.getConnection(URL, USER, PASS);

	            System.out.print("Enter task title: ");
	            String title = sc.nextLine();

	            String sql = "INSERT INTO tasks (title, status) VALUES (?, 'pending')";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, title);
	            ps.executeUpdate();

	            System.out.println("Task added successfully!");

	            con.close();
	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }

	    // -------------------- Mark Task Done --------------------
	    public static void markTaskDone(Scanner sc) {
	        try {
	            Connection con = DriverManager.getConnection(URL, USER, PASS);

	            System.out.print("Enter task ID to mark as done: ");
	            int id = sc.nextInt();

	            String sql = "UPDATE tasks SET status = 'done' WHERE id = ?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setInt(1, id);
	            int rows = ps.executeUpdate();

	            if (rows > 0)
	                System.out.println("Task marked as done!");
	            else
	                System.out.println("Invalid Task ID!");

	            con.close();
	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }

	    // -------------------- Delete Task --------------------
	    public static void deleteTask(Scanner sc) {
	        try {
	            Connection con = DriverManager.getConnection(URL, USER, PASS);

	            System.out.print("Enter task ID to delete: ");
	            int id = sc.nextInt();

	            String sql = "DELETE FROM tasks WHERE id = ?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setInt(1, id);
	            int rows = ps.executeUpdate();

	            if (rows > 0)
	                System.out.println("Task deleted!");
	            else
	                System.out.println("Invalid Task ID!");

	            con.close();
	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }

	    // -------------------- View All Tasks --------------------
	    public static void viewTasks() {
	        try {
	            Connection con = DriverManager.getConnection(URL, USER, PASS);

	            String sql = "SELECT * FROM tasks";
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery(sql);

	            System.out.println("\n--- All Tasks ---");
	            while (rs.next()) {
	                System.out.println(
	                        rs.getInt("id") + ". " +
	                        rs.getString("title") + "  (" +
	                        rs.getString("status") + ")"
	                );
	            }

	            con.close();
	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }
	}



