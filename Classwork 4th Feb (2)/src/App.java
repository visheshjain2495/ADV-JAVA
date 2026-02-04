//Create a JAVA Project and connect it with MySQL

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {

    public static void main(String[] args) {

        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/VIRGINDB",
                    "root",
                    "newpassword"
            );

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. Execute Query
            ResultSet rs = stmt.executeQuery("SELECT * FROM STUDENTS");

            // 5. Process Result
            while (rs.next()) {
                System.out.println(
                        rs.getInt("ROLL") + " " +
                        rs.getString("NAME") + " " +
                        rs.getString("ADDRESS")+ " " +
                        rs.getString("CONTACT")
                );
            }
            // 6. Close Connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}