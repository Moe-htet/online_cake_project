
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html><head><title>Login</title></head><body>
<h2>Login</h2>
<form method="post" action="user">
    <input type="hidden" name="action" value="login"/>
    Username: <input name="username"/><br/>
    Password: <input type="password" name="password"/><br/>
    <button type="submit">Login</button>
</form>
<p><a href="register.jsp">Register</a></p>
<c:if test="${param.error == '1'}">Invalid credentials</c:if>
</body></html>
