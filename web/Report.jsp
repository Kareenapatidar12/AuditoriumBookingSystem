<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ page import="java.util.*,model.Beanbooking,controller.Daobooking"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Auditorium Booking Report</title>
        <link rel="stylesheet" href="css/report.css">
    </head>
    <body>

        <h2>Auditorium Booking Report</h2>
        <%
            List<Beanbooking> list = Daobooking.getAllBookings();
            int totalBookings = list.size();
            double totalAmount = 0;
        %>
        <h3>Total Bookings : <%= totalBookings%></h3>
        <div class="table-container">
            <table>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Event</th>
                    <th>Date</th>
                    <th>Time Slot</th>
                    <th>Amount</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
                <%
                    for (Beanbooking b : list) {
                        totalAmount += b.getAmount();
                %>
                <tr>

                    <td><%= b.getId()%></td>
                    <td><%= b.getName()%></td>
                    <td><%= b.getEmail()%></td>
                    <td><%= b.getPhone()%></td>
                    <td><%= b.getEventName()%></td>
                    <td style="white-space:nowrap;"><%= b.getDate()%></td>
                    <td style="white-space:nowrap;"><%= b.getTimeSlot()%></td>
                    <td><%= b.getAmount()%></td>
                    <td>
                        <%
                            if ("Pending".equalsIgnoreCase(b.getStatus())) {%>

                        <span class="pending">Pending</span>

                        <%
                        } else if ("Approved".equalsIgnoreCase(b.getStatus())) {%>

                        <span class="approved">Approved</span>
                        <%
                        } else {%>
                        <span class="rejected">Rejected</span>
                        <%
                            }%>
                    </td>
                    <td class="action-column">
                        <%
                            if ("Pending".equalsIgnoreCase(b.getStatus())) {
                        %>
                        <div class="button-group">
                            <a class="approve"
                               href="Updatestatus?id=<%=b.getId()%>&status=Approved" onclick="return confirm('Approve this booking?');">Approve</a>
                            <a class="reject"
                               href="Updatestatus?id=<%=b.getId()%>&status=Rejected"onclick="return confirm('Reject this booking?');">Reject</a>
                        </div>
                        <%
                        } else if ("Approved".equalsIgnoreCase(b.getStatus())) {
                        %>
                        <span class="approved-text">Approved</span>
                        <%
                        } else {%>
                        <span class="rejected-text">Rejected</span>
                        <%
                            }
                        %>
                    </td>
                </tr>
                <%
                    }
                %>
                <tr class="total-row">
                    <th colspan="7">TOTAL AMOUNT</th>
                    <th><%= totalAmount%></th>
                    <th colspan="2"></th>
                </tr>
            </table>
        </div>
        <br>
        <a href="Admindashbord.jsp"
           class="add-btn">Back to Dashboard
        </a>
    </body>
</html>