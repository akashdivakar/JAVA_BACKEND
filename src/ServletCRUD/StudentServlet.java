import java.io.*;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    // Search and display
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try (Connection con = DBConnection.getConnection()) {
            int id = Integer.parseInt(request.getParameter("id"));
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM student_record WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h2>Student Details (ID: " + id + ")</h2>");
                out.println("<form action='StudentServlet' method='post'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("Name: <input type='text' name='name' value='"
                        + rs.getString("name") + "'><br><br>");
                out.println("Email: <input type='email' name='email' value='"
                        + rs.getString("email") + "'><br><br>");
                out.println("Course: <input type='text' name='course' value='"
                        + rs.getString("course") + "'><br><br>");
                out.println("<input type='submit' name='action' value='Update'>");
                out.println("<input type='submit' name='action' value='Delete'>");
                out.println("</form>");
            } else {
                out.println("<h3>Student not found</h3>");
            }
        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
        out.println("<a href='student.html'>Back</a>");
    }

    // Update or delete
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try (Connection con = DBConnection.getConnection()) {
            int id = Integer.parseInt(request.getParameter("id"));
            String action = request.getParameter("action");
            PreparedStatement ps;

            if ("Delete".equals(action)) {
                ps = con.prepareStatement("DELETE FROM student_record WHERE id = ?");
                ps.setInt(1, id);
            } else {
                ps = con.prepareStatement(
                        "UPDATE student_record SET name = ?, email = ?, course = ? WHERE id = ?");
                ps.setString(1, request.getParameter("name"));
                ps.setString(2, request.getParameter("email"));
                ps.setString(3, request.getParameter("course"));
                ps.setInt(4, id);
            }

            if (ps.executeUpdate() > 0) {
                out.println("<h3>" + action + " successful</h3>");
            } else {
                out.println("<h3>" + action + " failed: student not found</h3>");
            }
        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
        out.println("<a href='student.html'>Back</a>");
    }
}
