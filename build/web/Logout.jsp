<%
    String role = (String) session.getAttribute("role");
    session.invalidate();

    if (role != null && role.equals("kareena")) {
        response.sendRedirect("Admin.jsp");
    } else {
        response.sendRedirect("Login.jsp");
    }
%>
