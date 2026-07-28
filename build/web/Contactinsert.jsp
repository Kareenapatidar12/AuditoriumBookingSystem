<%@page import="controller.Contactsave"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Contact Insert</title>
    </head>
    <body>

        <jsp:useBean id="ob" class="model.Contact"/>
        <jsp:setProperty name="ob" property="*"/>
        <%
            int i = Contactsave.save(ob);
            if (i > 0) {
        %>
        <h2 style="color:green;">Contact submitted successfully</h2>
        <%
        } else {
        %> if
        <h2 style="color:red;">Please try again</h2>
        <%
            }
        %>
        <script>
            setTimeout(function () {
                window.location.href = "home";
            }, 3000);
        </script>
    </body>
</html>
