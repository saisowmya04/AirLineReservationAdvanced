
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Flight</title>
</head>
<body>
    <h2>Passenger Details</h2>

    <p style="color:red">${error}</p>

    <h3>Flight Information</h3>

    <p>Flight: ${flight.flightNumber}</p>
    <p>Airline: ${flight.airlineName}</p>
    <p>From: ${flight.source}</p>
    <p>To: ${flight.destination}</p>
    <p>Departure: ${flight.departureTime}</p>
    <p>Price per seat: ₹${flight.price}</p>
    <p>Available seats: ${flight.availableSeats}</p>

    <hr>

    <form action="${pageContext.request.contextPath}/booking/confirm"
          method="post">

        <input type="hidden" name="flightId" value="${flight.id}">

        <label>Passenger Name:</label><br>
        <input type="text" name="passengerName" required><br><br>

        <label>Passenger Age:</label><br>
        <input type="number" name="passengerAge"
               min="1" max="120" required><br><br>

        <label>Gender:</label><br>
        <select name="passengerGender" required>
            <option value="">Select Gender</option>
            <option value="Male">Male</option>
            <option value="Female">Female</option>
            <option value="Other">Other</option>
        </select><br><br>

        <label>Number of Seats:</label><br>
		<input type="number"
		name="numberOfSeats"
		min="1"
		max="${flight.availableSeats > 6 ? 6 : flight.availableSeats}"
		required><br><br>

        <button type="submit">Confirm Booking</button>
    </form>

    <br>

    <a href="${pageContext.request.contextPath}/search-flights">
        Back to Search
    </a>
</body>
</html>
