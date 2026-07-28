<%@page import="model.Beanlogin"%>
<%@page import="controller.Daologin"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Edit User</title>
        <link rel="stylesheet" href="css/edit.css">  <!-- aapka CSS -->
    </head>
    <body>
        <%
            int id = Integer.parseInt(request.getParameter("id"));
            Beanlogin b = Daologin.edit(id);
        %>
        <div class="container">
            <h2>Edit User</h2>
            <form action="Update.jsp" method="post">
                <!-- ID hidden -->
                <input type="hidden" name="id" value="<%= b.getId()%>">
                <label>Name:</label>
                <input type="text" name="name" value="<%= b.getName()%>" required>
                <label>Email:</label>
                <input type="email" name="email" value="<%= b.getEmail()%>" required>
                <label>Password:</label>
                <input type="password" name="password" value="<%= b.getPassword()%>" required>
                <label>Mobile:</label>
                <input type="text" name="number" value="<%= b.getNumber()%>" required>
                <button type="submit">Update</button>
            </form>
        </div>

    </body>
</html>
