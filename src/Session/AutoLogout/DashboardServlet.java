import java.io.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            // browser sent an old session ID, so the session has expired
            if (request.getRequestedSessionId() != null) {
                response.sendRedirect("LoginServlet?expired=true");
            } else {
                response.sendRedirect("LoginServlet");
            }
            return;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h2>Welcome, " + session.getAttribute("user") + "</h2>");
        out.println("<a href='DashboardServlet'>Refresh</a>");
    }
}
