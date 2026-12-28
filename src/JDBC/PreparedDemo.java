import java.sql.*;
import java.util.Scanner;

public class PreparedDemo {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college?createDatabaseIfNotExist=true",
                "root", System.getenv("DB_PASSWORD"));
        Scanner sc = new Scanner(System.in);

        // 1. Insert
        System.out.print("Enter id, name, mark, city: ");
        PreparedStatement ps = con.prepareStatement("INSERT INTO student VALUES (?, ?, ?, ?)");
        ps.setInt(1, sc.nextInt());
        ps.setString(2, sc.next());
        ps.setInt(3, sc.nextInt());
        ps.setString(4, sc.next());
        ps.executeUpdate();
        System.out.println("Inserted");

        // 2. Update mark
        System.out.print("Enter id and new mark: ");
        int id = sc.nextInt();
        int mark = sc.nextInt();
        ps = con.prepareStatement("UPDATE student SET mark = ? WHERE id = ?");
        ps.setInt(1, mark);
        ps.setInt(2, id);
        System.out.println(ps.executeUpdate() + " row updated");

        // 3. Display by ID
        System.out.print("Enter id to display: ");
        ps = con.prepareStatement("SELECT * FROM student WHERE id = ?");
        ps.setInt(1, sc.nextInt());
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            System.out.println(rs.getInt("id") + " " + rs.getString("name") + " "
                    + rs.getInt("mark") + " " + rs.getString("city"));
        } else {
            System.out.println("Student not found");
        }

        // 4. Display by city
        System.out.print("Enter city: ");
        ps = con.prepareStatement("SELECT * FROM student WHERE city = ?");
        ps.setString(1, sc.next());
        rs = ps.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " + rs.getString("name"));
        }

        // 5. Delete
        System.out.print("Enter id to delete: ");
        ps = con.prepareStatement("DELETE FROM student WHERE id = ?");
        ps.setInt(1, sc.nextInt());
        System.out.println(ps.executeUpdate() + " row deleted");

        con.close();
    }
}
