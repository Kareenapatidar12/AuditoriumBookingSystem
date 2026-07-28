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
        <title>Auditorium Booking System</title>
        <link href="css/style.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <header>
            <h1>AUDITORIUM BOOKING</h1>
            <nav>
                <a href="home">Home</a>
                <a href="about">About</a>
                <a href="contact">Contact</a>
                <a href="booking">Booking</a>
                <a href="logout">Logout</a>
                <span>Welcome, <%= username%></span> <!-- Display name -->

            </nav>
        </header>
        <!-- HERO SECTION -->
        <section class="hero">
            <img src="image/auditorium_main.png" class="hero-img" alt="Auditorium">
        </section>
        <!-- ABOUT AUDITORIUM -->
        <section class="about">
            <h2>About the Auditorium</h2>
            <p>
                Our auditorium is a modern, well-designed event venue built to host a wide range of activities
                including academic seminars, corporate conferences, cultural performances, and community
                gatherings. With tiered seating, professional sound and lighting systems, and a spacious stage,
                visitors enjoy a comfortable and engaging event experience.
                <br><br>
                Whether you are organizing a large conference or a cultural showcase, our auditorium provides
                the facilities and environment needed for a successful event. Users can easily check availability,
                select date and time slots, and book the auditorium securely through our online booking system.
            </p>
        </section>
        <!-- FEATURES SECTION -->
        <section class="features">
            <h2>Our Features</h2>

            <div class="feature-box" title="Spacious seating and well-organized layout for events of all sizes.">
                <img src="image/spacious.png" alt="Spacious Auditorium">
                <h3>Spacious Auditorium</h3>
                <p>Ample seating capacity for seminars, workshops, and cultural programs.</p>
            </div>

            <div class="feature-box" title="Ergonomic cushioned seats for audience comfort during long events.">
                <img src="image/Comfortable Seating.png" alt="Comfortable Seats">
                <h3>Comfortable Seats</h3>
                <p>Ergonomic cushioned seating ensures comfort for all attendees.</p>
            </div>

            <div class="feature-box" title="State-of-the-art sound system for clear audio and impactful presentations.">
                <img src="image/sound.png" alt="Advanced Sound System">
                <h3>Advanced Sound System</h3>
                <p>High-quality audio system for clear sound throughout the auditorium.</p>
            </div>
        </section>
        <!-- FOOTER -->
        <footer>
            <p>© 2025 Auditorium Booking System</p>
        </footer>

    </body>
</html>
