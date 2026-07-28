

<%@page import="controller.Daologin"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            int id = Integer.parseInt(request.getParameter("id"));
            int i = Daologin.delete(id);
            if (i > 0) {
        %>
        <h2 style="color:green;">data is delete</h2>
        <%
        } else {
        %> 
        <h2 style="color:red;">Please try again</h2>
        <%
            }
        %>
        <script>
            setTimeout(function () {
                window.location.href = "Manage.jsp";
            }, 1000);
        </script>
    </body>
</html>
