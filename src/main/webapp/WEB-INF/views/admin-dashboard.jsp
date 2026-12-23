
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
</head>
<body>
    <h1>Admin Dashboard</h1>

    <p style="color:red">${error}</p>

    <h2>Flight Management</h2>

    <a href="${pageContext.request.contextPath}/admin/flights/add">
        Add New Flight
    </a>

    <br><br>

    <table border="1" cellpadding="10">
        <tr>
            <th>ID</th>
            <th>Flight Number</th>
            <th>Airline</th>
            <th>Source</th>
            <th>Destination</th>
            <th>Departure</th>
            <th>Price</th>
            <th>Total Seats</th>
            <th>Available Seats</th>
            <th>Actions</th>
        </tr>

        <c:forEach var="flight" items="${flights}">
            <tr>
                <td>${flight.id}</td>
                <td>${flight.flightNumber}</td>
                <td>${flight.airlineName}</td>
                <td>${flight.source}</td>
                <td>${flight.destination}</td>
                <td>${flight.departureTime}</td>
                <td>${flight.price}</td>
                <td>${flight.totalSeats}</td>
                <td>${flight.availableSeats}</td>

                <td>
                    <a href="${pageContext.request.contextPath}/admin/flights/edit/${flight.id}">
                        Edit
                    </a>

                    <form method="post"
                          action="${pageContext.request.contextPath}/admin/flights/delete/${flight.id}"
                          style="display:inline">
                        <button type="submit">Delete</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <hr>

    <h2>All Bookings</h2>

    <table border="1" cellpadding="10">
        <tr>
            <th>Reference</th>
            <th>User</th>
            <th>Passenger</th>
            <th>Flight</th>
            <th>Seats</th>
            <th>Amount</th>
            <th>Status</th>
        </tr>

        <c:forEach var="booking" items="${bookings}">
            <tr>
                <td>${booking.bookingReference}</td>
                <td>${booking.user.name}</td>
                <td>${booking.passengerName}</td>
                <td>${booking.flight.flightNumber}</td>
                <td>${booking.numberOfSeats}</td>
                <td>${booking.totalAmount}</td>
                <td>${booking.status}</td>
            </tr>
        </c:forEach>
    </table>

    <br>

    <a href="${pageContext.request.contextPath}/logout">
        Logout
    </a>
</body>
</html>
