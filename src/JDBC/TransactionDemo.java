import java.sql.*;

public class TransactionDemo {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college?createDatabaseIfNotExist=true",
                "root", System.getenv("DB_PASSWORD"));
        Statement st = con.createStatement();
        con.setAutoCommit(false);

        // 1. Commit
        st.executeUpdate("INSERT INTO student VALUES (101, 'Ravi', 70, 'Chennai')");
        st.executeUpdate("INSERT INTO student VALUES (102, 'Meena', 85, 'Salem')");
        con.commit();
        System.out.println("Two records committed");

        // 2. Rollback
        st.executeUpdate("INSERT INTO student VALUES (103, 'John', 65, 'Trichy')");
        con.rollback();
        System.out.println("Insert rolled back");

        // 3. Savepoint: 104 stays, 105 and 106 are removed
        st.executeUpdate("INSERT INTO student VALUES (104, 'Sara', 78, 'Madurai')");
        Savepoint sp = con.setSavepoint();
        st.executeUpdate("INSERT INTO student VALUES (105, 'Vijay', 55, 'Erode')");
        st.executeUpdate("INSERT INTO student VALUES (106, 'Anu', 92, 'Chennai')");
        con.rollback(sp);
        con.commit();
        System.out.println("Rolled back to savepoint");

        // 4. Batch processing
        st.addBatch("INSERT INTO student VALUES (107, 'Deepa', 81, 'Salem')");
        st.addBatch("INSERT INTO student VALUES (108, 'Mani', 67, 'Chennai')");
        st.addBatch("INSERT INTO student VALUES (109, 'Latha', 74, 'Trichy')");
        st.addBatch("INSERT INTO student VALUES (110, 'Gopi', 89, 'Erode')");
        st.addBatch("INSERT INTO student VALUES (111, 'Nisha', 93, 'Madurai')");
        st.executeBatch();
        con.commit();
        System.out.println("Five records inserted using batch");

        // 5. Total students (counted with a loop)
        ResultSet rs = st.executeQuery("SELECT id FROM student");
        int total = 0;
        while (rs.next()) {
            total++;
        }
        System.out.println("Total students: " + total);

        con.close();
    }
}
