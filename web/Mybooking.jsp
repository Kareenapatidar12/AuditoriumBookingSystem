<%@page import="java.util.List"%>
<%@page import="model.Beanbooking"%>
<%@page import="controller.Daobooking"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>My Booking</title>
        <link href="css/mybooking.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <%
            String email = (String) session.getAttribute("email");

            List<Beanbooking> list = null;

            if (email != null) {
                list = Daobooking.myBooking(email);
            }%>
        <h2>My Booking Details</h2>
        <div class="table-container">
            <table>
                <tr>
                    <th>Event</th>
                    <th>Date</th>
                    <th>Time Slot</th>
                    <th>Amount</th>
                    <th>Status</th>
                </tr>
                <%
                    if (list != null && !list.isEmpty()) {
                        for (Beanbooking b : list) {
                %>
                <tr>
                    <td><%= b.getEventName()%></td>
                    <td><%= b.getDate()%></td>
                    <td><%= b.getTimeSlot()%></td>
                    <td><%= (int) b.getAmount()%></td>
                    <td>
                        <%
                            String status = b.getStatus();
                            if ("Pending".equalsIgnoreCase(status)) {
                        %>
                        <span class="pending">Your booking request has been submitted successfully.
                            <br>
                            Please wait for approval.
                        </span>
                        <%
                        } else if ("Approved".equalsIgnoreCase(status)) {
                        %>
                        <span class="approved">Congratulations! Your booking has been confirmed successfully</span>
                        <% } else {%>
                        <span class="rejected">
                            Sorry! Your booking request has been rejected.
                        </span>
                        <%
                            }
                        %>
                    </td>
                </tr>
                <%
                    }

                } else {
                %>

                <tr>
                    <td colspan="5" class="no-booking">
                        You have not made any auditorium booking yet.
                        <br>
                        Please book an auditorium first.
                    </td>
                </tr>
                <%
                    }
                %>
            </table>
             <a href="Home.jsp" class="link">← Back to Home</a>
        </div>

    </body>
</html>