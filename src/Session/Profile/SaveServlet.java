import java.io.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        session.setAttribute("id", request.getParameter("id"));
        session.setAttribute("name", request.getParameter("name"));
        session.setAttribute("course", request.getParameter("course"));
        response.sendRedirect("ProfileServlet");
    }
}
