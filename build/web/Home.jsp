<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Get username from session
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("Login.jsp"); // Redirect if not logged in
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Auditorium Booking</title>
        <link href="css/style.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <header>
            <h1>AUDITORIUM BOOKING</h1>
            <nav>
                <a href="home">Home</a>
                <a href="about">About</a>
                <a href="contact">Contact</a>
                <a href="mybook"> My Booking</a>
                <a href="logout">logout</a>
                <span> Welcome, <%= username%></span> <!-- Display name -->
            </nav>
        </header>
        <div class="hero">
            <img src="image/auditorium.png" alt=""/>
            <div class="overlay">
                <h1>Auditorium Booking System</h1>
                <p>Book your seats for an amazing event</p>
                <button onclick="location.href = 'BookingForm.jsp'">Book Now</button>
            </div>
        </div>
        <div class="features">
            <div class="feature-box">
                <img src="image/Comfortable Seating.png" alt="Comfortable Seating">
                <h3>Comfortable Seating</h3>
                <p>Comfortable seating for all attendees</p>
            </div>
            <div class="feature-box">
                <img src="image/sound.png" alt="Sound System">
                <h3>State-of-the-art Sound System</h3>
                <p>High-quality sound system for clear audio</p>
            </div>
            <div class="feature-box">
                <img src="image/spacious.png" alt="Spacious Venue">
                <h3>Spacious Venue</h3>
                <p>Ample space for large events</p>
            </div>
        </div>
        <footer>
            &copy; 2025 Auditorium Booking System
        </footer>
        <a href="Admin.jsp">Admin</a>
    </body>
</html>
