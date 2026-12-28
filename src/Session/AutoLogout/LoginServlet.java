import java.io.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if ("true".equals(request.getParameter("expired"))) {
            out.println("<h3>Session expired. Please log in again.</h3>");
        }
        if ("true".equals(request.getParameter("invalid"))) {
            out.println("<h3>Invalid username or password</h3>");
        }

        out.println("<h2>Login</h2>");
        out.println("<form action='LoginServlet' method='post'>");
        out.println("Username: <input type='text' name='username' required><br><br>");
        out.println("Password: <input type='password' name='password' required><br><br>");
        out.println("<input type='submit' value='Login'>");
        out.println("</form>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("student".equals(username) && "1234".equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            session.setMaxInactiveInterval(120);   // 120 seconds
            response.sendRedirect("DashboardServlet");
        } else {
            response.sendRedirect("LoginServlet?invalid=true");
        }
    }
}
