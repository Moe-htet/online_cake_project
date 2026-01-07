
package com.onlinecakeshop.servlet;

import com.onlinecakeshop.dao.CakeDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/cakes")
public class CakeController extends HttpServlet {
    private CakeDAO cakeDAO = new CakeDAO();

    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("cakes", cakeDAO.findAll());
        req.getRequestDispatcher("cakes.jsp").forward(req, resp);
    }
}
