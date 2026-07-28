<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Session check to prevent direct access
    String admin = (String) session.getAttribute("adminUser");
    if (admin == null) {
        response.sendRedirect("Admin.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Admin Dashboard</title>
        <link href="css/AdminDashboard.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <!-- Header -->
        <div class="header">
            <h2>🎭 Admin Dashboard</h2>
            <form action="Logout.jsp" method="post">
                <button class="logout-btn">Logout</button>
            </form>
        </div>
        <!-- Main Content -->
        <div class="container">
            <h3>Welcome, <%= admin%> 👋</h3>
            <div class="card-box">
                <div class="card">
                    <h4>📊 Reports</h4>
                    <p>See total bookings and total booking Amount</p>
                    <a href="Report.jsp">View</a>
                </div>
                <div class="card">
                    <h4>➕ Add New Booking</h4>
                    <p>Create a new booking record manually.</p>
                    <a href="BookingForm.jsp">Add</a>
                </div>
                <div class="card">
                    <h4>👥 Manage Users</h4>
                    <p>View or remove registered users.</p>
                    <a href="Manage.jsp">Manage</a>
                </div>
                <div class="card">
                    <h4>📊 Contact</h4>
                    <p>Contact inforamation</p>
                    <a href="Contactdata.jsp">View</a>
                </div>
            </div>
            <div class="footer">
                © 2025 Auditorium Booking System | Admin Panel
            </div>
        </div>
    </body>
</html>
