package cscorner;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse response)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        UserDao dao = new UserDao();

        if (dao.validateUser(username, password)) {

            HttpSession session = req.getSession();
            session.setAttribute("user", username);

            response.sendRedirect("welcome.jsp");

        } else {
            response.sendRedirect("login.jsp?error=invalid");
        }
    }
}