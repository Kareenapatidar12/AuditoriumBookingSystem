<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String user = request.getParameter("username");
    String pass = request.getParameter("password");

    String adminUser = "kareena";
    String adminPass = "1234";

    if (adminUser.equals(user) && adminPass.equals(pass)) {

        session.setAttribute("adminUser", user);
        session.setAttribute("role", "kareena");   // ✅ IMPORTANT LINE

        response.sendRedirect("Admindashbord.jsp");

    } else {
        response.sendRedirect("Admin.jsp?error=invalid");
    }
%>
