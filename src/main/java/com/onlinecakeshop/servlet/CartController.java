
package com.onlinecakeshop.servlet;

import com.onlinecakeshop.model.Cake;
import com.onlinecakeshop.dao.CakeDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/cart")
public class CartController extends HttpServlet {
    private CakeDAO cakeDAO = new CakeDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        HttpSession session = req.getSession();
        List<Cake> cart = (List<Cake>) session.getAttribute("cart");
        if (cart == null) cart = new ArrayList<>();

        if ("add".equals(action)) {
            int cakeId = Integer.parseInt(req.getParameter("cakeId"));
            Cake cake = cakeDAO.findById(cakeId);
            cart.add(cake);
            session.setAttribute("cart", cart);
            resp.sendRedirect("cart.jsp");
        } else if ("clear".equals(action)) {
            session.removeAttribute("cart");
            resp.sendRedirect("cart.jsp");
        } else {
            resp.sendRedirect("cakes.jsp");
        }
    }
}
