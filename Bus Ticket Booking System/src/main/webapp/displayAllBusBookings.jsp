<%@ page import="java.util.List" %>
<%@ page import="com.wipro.bus.bean.BusBookingBean" %>

<!DOCTYPE html>
<html>
<head>
    <title>All Bus Bookings</title>
</head>
<body>

<h2>All Bus Ticket Bookings</h2>

<%
    List<BusBookingBean> list =
        (List<BusBookingBean>) request.getAttribute("list");

    String message =
        (String) request.getAttribute("message");

    if (list != null && !list.isEmpty()) {
%>

<table border="1" cellpadding="5">
<tr>
    <th>Passenger Name</th>
    <th>Bus Number</th>
    <th>Travel Date</th>
    <th>Seat No</th>
    <th>Ticket No</th>
    <th>Remarks</th>
</tr>

<%
    for (BusBookingBean bean : list) {
%>

<tr>
    <td><%= bean.getPassengerName() %></td>
    <td><%= bean.getBusNumber() %></td>
    <td><%= bean.getTravelDate() %></td>
    <td><%= bean.getSeatNo() %></td>
    <td><%= bean.getTicketNo() %></td>
    <td><%= bean.getRemarks() %></td>
</tr>

<%
    }
%>

</table>

<%
    } else {
%>

<h3><%= message %></h3>

<%
    }
%>

<br><br>

<a href="menu.html">Back to Menu</a>

</body>
</html>

