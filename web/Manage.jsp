<%@page import="controller.Daologin,model.Beanlogin"%>
<%@page import="java.util.*"%>
<%@ page contentType="text/html;charset=UTF-8" %>



<html>
    <head>
        <title>Manage Users</title>
        <link href="css/managebooking.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <h2>👥 Manage Registered Users</h2>

        <!-- 🔍 Search Form -->
        <form method="get">
            <input type="text" name="search" placeholder="Search by name ">
            <input type="submit" value="Search">
        </form>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Password</th>
                <th>Number</th>
                <th>Action</th>
            </tr>
            <%
                String search = request.getParameter("search");
                List<Beanlogin> list;

                if (search != null && !search.trim().equals("")) {
                    list = Daologin.search(search);   // 🔍 SEARCH RESULT
                } else {
                    list = Daologin.read();           // 📋 ALL USERS
                }
                for (Beanlogin o : list) {
            %>
            <tr>
                <td><%= o.getId()%></td>
                <td><%= o.getName()%></td>
                <td><%= o.getEmail()%></td>
                <td><%= o.getPassword()%></td>
                <td><%= o.getNumber()%></td>
                <td>
                    <a href="Edit.jsp?id=<%= o.getId()%>">
                        <button class="edit-btn">Edit</button>
                    </a>
                    <a href="Delete.jsp?id=<%= o.getId()%>"
                       onclick="return confirm('Are you sure?');">
                        <button class="delete-btn">Delete</button>
                    </a>
                </td>
            </tr>
            <%
                }
            %>
        </table>
        <a href="Admindashbord.jsp" class="add-btn">⬅ Back to Dashboard</a>
    </body>
</html>
