import java.sql.*;

public class FetchDataDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";  // your database name
        String user = "root";   // your MySQL username
        String password = "root"; // your MySQL password

        try {
            // Step 1: Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Database Connected Successfully!");

            // Step 3: Create a statement
            Statement stmt = con.createStatement();

            // Step 4: Execute query
            ResultSet rs = stmt.executeQuery("SELECT * FROM employee");

            // Step 5: Process results
            System.out.println("\nEmployee Table Data:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("name") + " - " + rs.getDouble("salary"));
            }

            // Step 6: Close connection
            rs.close();
            stmt.close();
            con.close();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
