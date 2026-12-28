import java.sql.*;

public class CallableDemo {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college?createDatabaseIfNotExist=true",
                "root", System.getenv("DB_PASSWORD"));
        Statement st = con.createStatement();

        // Create the stored procedures
        st.execute("DROP PROCEDURE IF EXISTS addStudent");
        st.execute("CREATE PROCEDURE addStudent(IN p_id INT, IN p_name VARCHAR(50), "
                + "IN p_mark INT, IN p_city VARCHAR(30)) "
                + "INSERT INTO student VALUES (p_id, p_name, p_mark, p_city)");
        st.execute("DROP PROCEDURE IF EXISTS updateMark");
        st.execute("CREATE PROCEDURE updateMark(IN p_id INT, IN p_mark INT) "
                + "UPDATE student SET mark = p_mark WHERE id = p_id");
        st.execute("DROP PROCEDURE IF EXISTS deleteStudent");
        st.execute("CREATE PROCEDURE deleteStudent(IN p_id INT) "
                + "DELETE FROM student WHERE id = p_id");
        st.execute("DROP PROCEDURE IF EXISTS showStudent");
        st.execute("CREATE PROCEDURE showStudent(IN p_id INT) "
                + "SELECT * FROM student WHERE id = p_id");
        st.execute("DROP PROCEDURE IF EXISTS getMark");
        st.execute("CREATE PROCEDURE getMark(IN p_id INT, OUT p_mark INT) "
                + "SELECT mark INTO p_mark FROM student WHERE id = p_id");

        // 1. Insert
        CallableStatement cs = con.prepareCall("{call addStudent(?, ?, ?, ?)}");
        cs.setInt(1, 201);
        cs.setString(2, "Divya");
        cs.setInt(3, 82);
        cs.setString(4, "Chennai");
        cs.executeUpdate();
        System.out.println("Inserted");

        // 2. Update
        cs = con.prepareCall("{call updateMark(?, ?)}");
        cs.setInt(1, 201);
        cs.setInt(2, 90);
        cs.executeUpdate();
        System.out.println("Updated");

        // 4. Display using IN parameter
        cs = con.prepareCall("{call showStudent(?)}");
        cs.setInt(1, 201);
        ResultSet rs = cs.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " + rs.getString("name") + " "
                    + rs.getInt("mark") + " " + rs.getString("city"));
        }

        // 5. Get mark using OUT parameter
        cs = con.prepareCall("{call getMark(?, ?)}");
        cs.setInt(1, 201);
        cs.registerOutParameter(2, Types.INTEGER);
        cs.execute();
        System.out.println("Mark: " + cs.getInt(2));

        // 3. Delete (done last so the record can be displayed first)
        cs = con.prepareCall("{call deleteStudent(?)}");
        cs.setInt(1, 201);
        cs.executeUpdate();
        System.out.println("Deleted");

        con.close();
    }
}
