<%-- 
    Document   : login
    Created on : Feb 24, 2026, 3:19:40 AM
    Author     : ThongNT2025
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
    </head>
    <body>
        <form action="mainController" method="post">
            <h3><label>User Id: <input type="text" name="userId"></label></h3>
            <h3><label>Password: <input type="password" name="password"></label></h3>
            <input type="submit" value="Login">
            <input type="hidden" name="action" value="login">
        </form>
        
        <h2 style="color: red"><strong>${error}</strong></h2>
        
    </body>
</html>
