
<%@ page import="java.util.List" %>
<%@ page import="com.onlinecakeshop.model.Cake" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- Simple page that expects a 'cakes' attribute set by /cakes --%>
<html><head><title>Cakes</title></head><body>
<h2>Available Cakes</h2>
<form action="cart" method="post">
<table border="1">
<tr><th>Name</th><th>Flavor</th><th>Size</th><th>Price</th><th>Action</th></tr>
<% List<Cake> cakes = (List<Cake>) request.getAttribute("cakes");
   if (cakes != null) {
     for (Cake c : cakes) { %>
       <tr>
         <td><%= c.getName() %></td>
         <td><%= c.getFlavor() %></td>
         <td><%= c.getSize() %></td>
         <td><%= c.getPrice() %></td>
         <td>
           <input type="hidden" name="cakeId" value="<%= c.getCakeId() %>"/>
           <button type="submit" name="action" value="add">Add to Cart</button>
         </td>
       </tr>
<%   }
   } %>
</table>
</form>
<p><a href="cart.jsp">View Cart</a></p>
</body></html>
