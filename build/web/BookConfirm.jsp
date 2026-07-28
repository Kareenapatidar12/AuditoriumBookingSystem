<%@ page contentType="text/html;charset=UTF-8"%>
<%@page import="model.Beanbooking"%>
<%@page import="controller.Daobooking"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Booking Confirmation</title>
        <link href="css/confirm.css"rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <div class="msg-box">
            <!-- Bean Object -->
            <jsp:useBean id="ob"class="model.Beanbooking"/>
            <jsp:setProperty property="*" name="ob"/>
            <%
                // Check booking availability
                int count = Daobooking.check(ob);
                // PAST DATE
                if (count == -1) {
            %>
            <p class="error">
                Past year / past date booking not allowed
            </p>
            <a href="BookingForm.jsp">Go Back</a>
            <%
            } // DUPLICATE BOOKING
            else if (count > 0) {
            %>
            <p class="error">
                ⚠️ Sorry!Auditorium already booked for
                <%= ob.getDate()%>
                (<%= ob.getTimeSlot()%>)
            </p>
            <a href="BookingForm.jsp">Go Back</a>
            <%
            } // NEW BOOKING
            else {
                int row = Daobooking.insert(ob);
                if (row > 0) {
            %>
            <!-- ==================================
                 BOOKING REQUEST SUCCESS
            =================================== -->
            <p class="success"> 🟡 Booking Request Submitted</p>
            <p class="pending-message">Your booking request has been submitted successfully.<br><br>Please wait for Admin approval.</p>
            <p><strong>Name:</strong><%= ob.getName()%></p>
            <p><strong>Event:</strong><%= ob.getEventName()%></p>
            <p><strong>Date:</strong><%= ob.getDate()%></p>
            <p><strong>Time Slot:</strong><%= ob.getTimeSlot()%></p>
            <p><strong>Amount:</strong>₹<%= ob.getAmount()%></p>
            <!-- Status -->
            <p class="status-pending">
                <strong>Status:</strong>
                <span>Pending</span>
            </p>
            <br>
            <!-- Book Another -->
            <a href="home">Book Another</a>
            <%
            } // INSERT FAILED
            else {
            %>
            <p class="error">Error!Booking failed,please try again.</p>
            <a href="BookingForm.jsp">Back to Form</a>
            <%
                    }
                }
            %>
        </div>
    </body>
</html>