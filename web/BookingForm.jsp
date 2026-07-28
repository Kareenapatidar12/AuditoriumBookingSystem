<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String name = (String) session.getAttribute("username");
    String email = (String) session.getAttribute("email");

    if (name == null || email == null) {
        response.sendRedirect("Login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Auditorium Booking Form</title>
        <link href="css/form.css" rel="stylesheet" type="text/css"/>
        <script>
            function calculateAmount() {
            let slot = document.getElementById("timeSlot").value;
            let amountField = document.getElementById("amount");
            let price = 0;
            if (slot === "Morning (9 AM - 12 PM)")
                    price = 4000;
            else if (slot === "Afternoon (1 PM - 4 PM)")
                    price = 3500;
            else if (slot === "Evening (5 PM - 8 PM)")
                    price = 5000;
            amountField.value = price;
            }
        </script>
    </head>
    <body>
        <div class="container">
            <h2>🎫 Auditorium Booking</h2>
            <form action="BookConfirm.jsp" method="post">
                <label>Name:</label>
                <input type="text"name="name"value="<%=name%>"readonly>
                <label>Email:</label>
                <input type="email" name="email"value="<%=email%>"readonly>
                <label>Phone:</label>
                <input type="text"name="phone"required>
                <label>Event Name:</label>
                <select name="eventName" required>
                    <option value="">-- Select Event Type --</option>
                    <option>Seminar</option>
                    <option>Workshop</option>
                    <option>Conference</option>
                    <option>Guest Lecture</option>
                    <option>Training Program</option>
                    <option>Cultural Program</option>
                    <option>Annual Function</option>
                    <option>Fresher Party</option>
                    <option>Farewell Party</option>
                    <option>Award Ceremony</option>
                    <option>Other</option>
                </select>
                <label>Date:</label>
                <input type="date"name="date" min="<%=java.time.LocalDate.now()%>"required>
                <label>Time Slot:</label>
                <select id="timeSlot"name="timeSlot" onchange="calculateAmount()"required>
                    <option value="">-- Select --</option>
                    <option value="Morning (9 AM - 12 PM)">Morning (9 AM - 12 PM)</option>

                    <option value="Afternoon (1 PM - 4 PM)"> Afternoon (1 PM - 4 PM)</option>

                    <option value="Evening (5 PM - 8 PM)">Evening (5 PM - 8 PM)</option>
                </select>
                <label>Amount (₹):</label>
                <input type="text" id="amount"name="amount"readonly>
                <button type="submit">Book Now</button>
            </form>
            <a href="Home.jsp" class="link">
                Back to Home
            </a>
        </div>
    </body>
</html>