<%-- 
    Document   : homestay
    Created on : Feb 26, 2026, 3:28:03 PM
    Author     : Nguyễn Khoa Nguyên 
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello ${sessionScope.user.fullname}</h1>


        <ul>
            <li>
                <h2><a href="mainController?action=logout">Logout</a></h2>
            </li>
        </ul>
        <h2>Search</h2>
        <form action="mainController">
            <h3>
                <label>Search homestays: </label>
                <input type="text" name="address" placeholder="Enter address" value="${param.address}">
                <input type="submit" value="Search">
                <input type="hidden" name="action" value="search">
            </h3>
        </form>

        <c:if test="${not empty requestScope.homestays}">
            <table border="2">
                <tr>
                    <th>No</th>
                    <th>HomeID</th>
                    <th>Description</th>
                    <th>Price</th>
                    <th>Address</th>
                    <th>UserID</th>
                    <th>Action</th>
                </tr>
                <c:forEach var="i" items="${requestScope.homestays}" varStatus="loop">
                    <tr>                   
                        <td>${loop.count}</td>
                        <td>${i.homeID}</td>
                        <td>${i.description}</td>
                        <td>${i.price}</td>
                        <td>${i.address}</td>
                        <td>${i.userID.userID}</td>
                        <td>
                            <form action="mainController" method="post" style="display:inline;">
                                <input type="hidden" name="homeID" value="${i.homeID}">
                                <input type="hidden" name="action" value="delete">
                                <button type="submit"
                                        onclick="return confirm('Are you sure to delete this homestay?')">
                                    Delete
                                </button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
        <h2 style="color: red"><strong>${error}</strong></h2>
        <h2 style="color: cornflowerblue"><strong>${delete}</strong></h2>

    </body>
</html>
