import java.sql.*;

public class StatementDemo {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college?createDatabaseIfNotExist=true",
                "root", System.getenv("DB_PASSWORD"));
        Statement st = con.createStatement();
        st.executeUpdate("DROP TABLE IF EXISTS student");
        st.executeUpdate("CREATE TABLE student (id INT PRIMARY KEY, "
                + "name VARCHAR(50), mark INT, city VARCHAR(30))");

        
        st.executeUpdate("INSERT INTO student VALUES (1, 'Arun', 75, 'Chennai')");
        st.executeUpdate("INSERT INTO student VALUES (2, 'Priya', 88, 'Madurai')");
        st.executeUpdate("INSERT INTO student VALUES (3, 'Kumar', 60, 'Salem')");
        System.out.println("Records inserted");


        System.out.println("--- All Students ---");
        ResultSet rs = st.executeQuery("SELECT * FROM student");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " + rs.getString("name") + " "
                    + rs.getInt("mark") + " " + rs.getString("city"));
        }

        
        st.executeUpdate("UPDATE student SET mark = 95 WHERE name = 'Arun'");
        System.out.println("Arun's mark updated");

    
        st.executeUpdate("DELETE FROM student WHERE id = 3");
        System.out.println("Student 3 deleted");

        
        System.out.println("--- Marks above 80 ---");
        rs = st.executeQuery("SELECT * FROM student WHERE mark > 80");
        while (rs.next()) {
            System.out.println(rs.getString("name") + " " + rs.getInt("mark"));
        }

        con.close();
    }
}
