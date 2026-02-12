<form action="<%=request.getContextPath()%>/MainServlet" method="post">

    <input type="hidden" name="operation" value="viewRecord">

    Passenger Name:
    <input type="text" name="passengerName" required>
    <br><br>

    Travel Date:
    <input type="date" name="travelDate" required>
    <br><br>

    <input type="submit" value="View Booking">

</form>
