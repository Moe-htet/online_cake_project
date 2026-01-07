
<%@ page import="java.util.List" %>
<%@ page import="com.onlinecakeshop.model.Cake" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html><head><title>Cart</title></head><body>
<h2>Your Cart</h2>
<% List<Cake> cart = (List<Cake>) session.getAttribute("cart");
   if (cart == null || cart.isEmpty()) { %>
     <p>Cart is empty.</p>
<% } else { %>
  <form method="post" action="order">
    <table border="1">
    <tr><th>Name</th><th>Price</th></tr>
    <% double total = 0;
       for (Cake c : cart) { total += c.getPrice(); %>
        <tr><td><%= c.getName() %></td><td><%= c.getPrice() %></td></tr>
    <% } %>
    </table>
    <p>Total: <%= total %></p>
    Delivery Address: <input name="address" required/><br/>
    <button type="submit">Place Order</button>
  </form>
  <form method="post" action="cart"><button name="action" value="clear">Clear Cart</button></form>
<% } %>
<p><a href="cakes">Continue Shopping</a></p>
</body></html>
