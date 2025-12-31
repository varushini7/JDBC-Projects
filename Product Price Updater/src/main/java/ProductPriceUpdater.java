import java.sql.*;
import java.util.Scanner;

public class ProductPriceUpdater {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/shopdb";
        String user = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            while (true) {

                System.out.print("\nEnter Product ID (0 to Exit): ");
                int id = sc.nextInt();

                if (id == 0) {
                    System.out.println("Exiting... Thank you!");
                    break;
                }

                System.out.print("Enter New Price: ");
                double newPrice = sc.nextDouble();

                String query = "UPDATE products SET price = ? WHERE id = ?";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setDouble(1, newPrice);
                pst.setInt(2, id);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    System.out.println("✅ Price Updated Successfully!");
                } else {
                    System.out.println("❌ Product ID not found. Try again.");
                }

                System.out.println("\nDo you want to update another product? (yes/no)");
                String choice = sc.next();

                if (!choice.equalsIgnoreCase("yes")) {
                    System.out.println("Exiting... Bye!");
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