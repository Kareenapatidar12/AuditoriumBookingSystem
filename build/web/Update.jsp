

<%@page import="controller.Daologin,model.Beanlogin"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <jsp:useBean id="ob" class="model.Beanlogin"/>
        <jsp:setProperty property="*" name="ob"/>
        <%
           int i= Daologin.update(ob);
    if (i > 0) {
%>
        <h2 style="color:green;">update  data submitted successfully</h2>
<%
    } else {
%> 
        <h2 style="color:red;"> not update data </h2>
<%
    }
%>

<script>
    setTimeout(function () {
        window.location.href = "Manage.jsp";
    }, 3000);
</script>
    </body>
</html>
