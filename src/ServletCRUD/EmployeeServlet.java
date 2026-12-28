import java.io.*;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO employee VALUES (?, ?, ?, ?, ?)");
            ps.setInt(1, Integer.parseInt(request.getParameter("id")));
            ps.setString(2, request.getParameter("name"));
            ps.setString(3, request.getParameter("email"));
            ps.setString(4, request.getParameter("department"));
            ps.setDouble(5, Double.parseDouble(request.getParameter("salary")));
            ps.executeUpdate();
            out.println("<h3>Employee saved successfully</h3>");
        } catch (Exception e) {
            out.println("<h3>Failed to save: " + e.getMessage() + "</h3>");
        }
        out.println("<a href='employee.html'>Back</a>");
    }
}
