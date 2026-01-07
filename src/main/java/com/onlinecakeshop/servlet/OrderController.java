
package com.onlinecakeshop.servlet;

import com.onlinecakeshop.dao.OrderDAO;
import com.onlinecakeshop.dao.OrderItemDAO;
import com.onlinecakeshop.model.Order;
import com.onlinecakeshop.model.OrderItem;
import com.onlinecakeshop.model.User;
import com.onlinecakeshop.model.Cake;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/order")
public class OrderController extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAO();
    private OrderItemDAO itemDAO = new OrderItemDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        User user = (User) session.getAttribute("user");
        List<Cake> cart = (List<Cake>) session.getAttribute("cart");
        String address = req.getParameter("address");
        if (cart == null || cart.isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }
        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setDeliveryAddress(address);
        int orderId = orderDAO.createOrder(order);
        if (orderId > 0) {
            for (Cake c : cart) {
                OrderItem it = new OrderItem();
                it.setOrderId(orderId);
                it.setCakeId(c.getCakeId());
                it.setQuantity(1);
                it.setPrice(c.getPrice());
                itemDAO.createItem(it);
            }
            session.removeAttribute("cart");
            resp.sendRedirect("orderHistory.jsp");
        } else {
            resp.sendRedirect("checkout.jsp?error=1");
        }
    }
}
