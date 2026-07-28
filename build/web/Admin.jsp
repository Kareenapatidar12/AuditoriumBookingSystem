<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Admin Login</title>
        <link href="css/admin.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>

        <div class="login-container">
            <h2>🔐 Admin Login</h2>
            <%
                String msg = request.getParameter("error");
                if ("invalid".equals(msg)) {
            %>
            <p class="error">Invalid username or password!</p>
            <% }%>
            <form action="vaild" method="post">
                <input type="text" name="username" placeholder="Enter Username" required><br>
                <input type="password" name="password" placeholder="Enter Password" required><br>
                <button type="submit" class="btn-login">Login</button>
            </form>

            <a href="Home.jsp" class="link">← Back to Home</a>
        </div>

    </body>
</html>
