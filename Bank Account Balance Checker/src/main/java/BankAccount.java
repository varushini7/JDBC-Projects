import java.sql.*;
import java.util.Scanner;

public class BankAccount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bankdb";
        String user = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            while (true) {

                System.out.print("\nEnter Account Number: ");
                int accNo = sc.nextInt();

                String query = "SELECT holder_name, balance FROM accounts WHERE acc_no = ?";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setInt(1, accNo);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    System.out.println("\nAccount Found!");
                    System.out.println("Account Holder : " + rs.getString("holder_name"));
                    System.out.println("Available Balance : ₹" + rs.getDouble("balance"));

                    // only AFTER success ask user
                    System.out.print("\nDo you want to check another account? (yes/no): ");
                    String again = sc.next();

                    if (!again.equalsIgnoreCase("yes")) {
                        System.out.println("Exiting... Bye!");
                        break;
                    }
                }
                else {
                    System.out.println("\n❌ Account Not Found!");
                    System.out.println("Please enter a valid account number.\n");
                    // directly continues loop — NO leaving option here
                }
            }

            sc.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}