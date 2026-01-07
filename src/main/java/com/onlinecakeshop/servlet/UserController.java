
package com.onlinecakeshop.servlet;

import com.onlinecakeshop.dao.UserDAO;
import com.onlinecakeshop.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/user")
public class UserController extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("register".equals(action)) {
            User u = new User();
            u.setUsername(req.getParameter("username"));
            u.setPassword(req.getParameter("password"));
            u.setEmail(req.getParameter("email"));
            userDAO.register(u);
            resp.sendRedirect("login.jsp");
        } else if ("login".equals(action)) {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            User user = userDAO.login(username, password);
            if (user != null) {
                HttpSession s = req.getSession();
                s.setAttribute("user", user);
                resp.sendRedirect("cakes.jsp");
            } else {
                resp.sendRedirect("login.jsp?error=1");
            }
        }
    }

    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("logout".equals(action)) {
            HttpSession s = req.getSession(false);
            if (s != null) s.invalidate();
            resp.sendRedirect("index.jsp");
        } else {
            resp.sendRedirect("index.jsp");
        }
    }
}
