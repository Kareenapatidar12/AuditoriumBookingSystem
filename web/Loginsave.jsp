<%@ page import="controller.Daologin" %>
<%@ page import="model.Beanlogin" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login Save</title>
</head>
<body>

<jsp:useBean id="ob" class="model.Beanlogin"/>
<jsp:setProperty name="ob" property="*"/>
<%
    int i = Daologin.save(ob);
    if(i == 1){
        String name = ob.getName();
session.setAttribute("username", name);
session.setAttribute("email", ob.getEmail());
        // Redirect instead of jsp:forward inside scriptlet
        response.sendRedirect("Home.jsp");
    } else {
%>
        <h4 style='color:red; text-align:center;'>Login failed! Fields may be empty or invalid.</h4>
<%
        response.sendRedirect("Login.jsp");
    }
%>
</body>
</html>
