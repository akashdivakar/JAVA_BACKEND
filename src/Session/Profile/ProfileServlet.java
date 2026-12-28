import java.io.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            response.sendRedirect("index.html");
            return;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h2>Student Profile</h2>");
        out.println("<p>ID: " + session.getAttribute("id") + "</p>");
        out.println("<p>Name: " + session.getAttribute("name") + "</p>");
        out.println("<a href='CourseServlet'>View Course</a><br>");
        out.println("<a href='LogoutServlet'>Logout</a>");
    }
}
