
<%@page import="controller.Contactsave"%>
<%@page import="model.Contact"%>
<%@page import="java.util.List"%>
<%@ page import="java.sql.*,model.Beanbooking" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>View All Bookings</title>
        <link href="css/contactdata.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <div class="container">
            <h2>Contact information to user</h2>

            <table>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>message</th>
                    <th>creted date</th>     
                </tr>

                <%
                List<Contact> ob = Contactsave.read();

                for (Contact obj : ob) {%>
                <tr>
                    <td><%= obj.getId()%></td>
                    <td><%= obj.getName()%></td>
                    <td><%= obj.getEmail()%></td>
                    <td><%= obj.getMessage()%></td>
                    <td><%= obj.getCreatedAt()%></td>

                </tr>
                <%}%>
            </table>

            <center>
                <a href="Admindashbord.jsp">⬅ Back to Dashboard</a>
            </center>
        </div>
    </body>
</html>
