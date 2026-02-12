<%@ page import="com.wipro.bus.bean.BusBookingBean" %>

<!DOCTYPE html>
<html>
<head>
    <title>Bus Booking Details</title>
</head>
<body>

<h2>Bus Ticket Booking Details</h2>

<%
    BusBookingBean bean =
        (BusBookingBean) request.getAttribute("bean");

    String message =
        (String) request.getAttribute("message");

    if (bean != null) {
%>

<table border="1" cellpadding="5">

    <tr>
        <td>Passenger Name</td>
        <td><%= bean.getPassengerName() %></td>
    </tr>

    <tr>
        <td>Bus Number</td>
        <td><%= bean.getBusNumber() %></td>
    </tr>

    <tr>
        <td>Travel Date</td>
        <td><%= bean.getTravelDate() %></td>
    </tr>

    <tr>
        <td>Seat No</td>
        <td><%= bean.getSeatNo() %></td>
    </tr>

    <tr>
        <td>Ticket No</td>
        <td><%= bean.getTicketNo() %></td>
    </tr>

    <tr>
        <td>Remarks</td>
        <td><%= bean.getRemarks() %></td>
    </tr>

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
