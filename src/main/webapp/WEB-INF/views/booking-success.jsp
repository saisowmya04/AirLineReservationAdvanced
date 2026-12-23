
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Booking Successful</title>
</head>
<body>
    <h1 style="color:green">Booking Confirmed!</h1>

    <h3>Your flight has been booked successfully.</h3>

    <p>
        Booking Reference:
        <strong>${booking.bookingReference}</strong>
    </p>

    <p>Passenger Name: ${booking.passengerName}</p>

    <p>Flight Number: ${booking.flight.flightNumber}</p>

    <p>Source: ${booking.flight.source}</p>

    <p>Destination: ${booking.flight.destination}</p>

    <p>Number of Seats: ${booking.numberOfSeats}</p>

    <p>Total Amount: ₹${booking.totalAmount}</p>

    <p>Status: ${booking.status}</p>

    <a href="${pageContext.request.contextPath}/my-bookings">
        View My Bookings
    </a>

    <br><br>

    <a href="${pageContext.request.contextPath}/dashboard">
        Dashboard
    </a>
</body>
</html>
