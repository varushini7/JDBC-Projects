import java.sql.*;
import java.util.Scanner;

public class StudentRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        // DB Details
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb","root", "root");

            String query = "INSERT INTO students(name, roll, dept) VALUES (?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setInt(2, roll);
            pst.setString(3, dept);

            int rows = pst.executeUpdate();

            if(rows > 0)
                System.out.println("Student Registered Successfully!");
            else
                System.out.println("Failed to Register Student");

            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }

        sc.close();
    }
}