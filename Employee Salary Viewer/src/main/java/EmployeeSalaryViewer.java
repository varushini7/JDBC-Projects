import java.sql.*;
import java.util.Scanner;

public class EmployeeSalaryViewer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/companydb";
        String user = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            while (true) {

                int empId;

                while (true) {
                    System.out.print("\nEnter Employee ID: ");
                    empId = sc.nextInt();

                    String query = "SELECT name, salary FROM employees WHERE emp_id = ?";
                    PreparedStatement pst = con.prepareStatement(query);
                    pst.setInt(1, empId);

                    ResultSet rs = pst.executeQuery();

                    if (rs.next()) {
                        System.out.println("\nEmployee Found!");
                        System.out.println("Name   : " + rs.getString("name"));
                        System.out.println("Salary : ₹" + rs.getDouble("salary"));
                        break;   // valid id -> break inner loop
                    } 
                    else {
                        System.out.println("\n❌ Employee Not Found!");
                        System.out.println("Please enter a valid employee ID.\n");
                    }
                }

                System.out.print("\nDo you want to search again? (yes/no): ");
                String choice = sc.next();

                if (!choice.equalsIgnoreCase("yes")) {
                    System.out.println("Exiting... Thank you!");
                    break;
                }
            }

            sc.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}