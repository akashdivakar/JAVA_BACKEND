import java.sql.*;

public class Setup {
    public static void main(String[] args) throws Exception {
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            st.executeUpdate("CREATE TABLE IF NOT EXISTS employee (id INT PRIMARY KEY, "
                    + "name VARCHAR(50), email VARCHAR(50), department VARCHAR(30), salary DOUBLE)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS student_record (id INT PRIMARY KEY, "
                    + "name VARCHAR(50), email VARCHAR(50), course VARCHAR(30))");
            st.executeUpdate("INSERT IGNORE INTO student_record VALUES "
                    + "(1, 'Arun', 'arun@gmail.com', 'Java'), "
                    + "(2, 'Priya', 'priya@gmail.com', 'Python'), "
                    + "(3, 'Kumar', 'kumar@gmail.com', 'Testing')");
            System.out.println("Tables are ready");
        }
    }
}
