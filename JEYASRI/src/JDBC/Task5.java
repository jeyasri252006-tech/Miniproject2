package JDBC;


	import java.sql.*;
	import java.util.*;

	public class Task5 {

	    static final String URL = "jdbc:mysql://localhost:3306/quiz_game";
	    static final String USER = "root";
	    static final String PASS = "";

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        while (true) {
	            int score = playQuiz(sc);

	            System.out.println("\n--- Final Score: " + score + "/5 ---");

	            System.out.print("Do you want to play again? (Y/N): ");
	            String choice = sc.next();

	            if (!choice.equalsIgnoreCase("Y")) {
	                System.out.println("Thank you for playing!");
	                break;
	            }
	        }
	    }

	    // --------------------------------------
	    // PLAY QUIZ
	    // --------------------------------------
	    public static int playQuiz(Scanner sc) {
	        int score = 0;

	        try {
	            Connection con = DriverManager.getConnection(URL, USER, PASS);

	            // fetch 5 questions
	            String sql = "SELECT * FROM questions ORDER BY id LIMIT 5";
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery(sql);

	            while (rs.next()) {

	                System.out.println("\nQ: " + rs.getString("question_text"));
	                System.out.println("A) " + rs.getString("option_a"));
	                System.out.println("B) " + rs.getString("option_b"));
	                System.out.println("C) " + rs.getString("option_c"));
	                System.out.println("D) " + rs.getString("option_d"));

	                System.out.print("Enter your answer (A/B/C/D): ");
	                String ans = sc.next();

	                String correct = rs.getString("correct_answer");

	                if (ans.equalsIgnoreCase(correct)) {
	                    score++;
	                }
	            }

	            con.close();

	        } catch (Exception e) {
	            System.out.println("Error: " + e);
	        }

	        return score;
	    }
	}



