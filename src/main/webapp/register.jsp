
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html><head><title>Register</title></head><body>
<h2>Register</h2>
<form method="post" action="user">
    <input type="hidden" name="action" value="register"/>
    Username: <input name="username"/><br/>
    Password: <input type="password" name="password"/><br/>
    Email: <input name="email"/><br/>
    <button type="submit">Register</button>
</form>
</body></html>
