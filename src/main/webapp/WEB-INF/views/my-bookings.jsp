
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Bookings</title>
</head>
<body>
    <h2>My Flight Bookings</h2>

    <p style="color:red">${error}</p>

    <c:choose>
        <c:when test="${not empty bookings}">

            <table border="1" cellpadding="10">
                <tr>
                    <th>Reference</th>
                    <th>Passenger</th>
                    <th>Flight</th>
                    <th>Source</th>
                    <th>Destination</th>
                    <th>Seats</th>
                    <th>Total Amount</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>

                <c:forEach var="booking" items="${bookings}">
                    <tr>
                        <td>${booking.bookingReference}</td>
                        <td>${booking.passengerName}</td>
                        <td>${booking.flight.flightNumber}</td>
                        <td>${booking.flight.source}</td>
                        <td>${booking.flight.destination}</td>
                        <td>${booking.numberOfSeats}</td>
                        <td>₹${booking.totalAmount}</td>
                        <td>${booking.status}</td>

                        <td>
                            <c:if test="${booking.status == 'CONFIRMED'}">
                                <form method="post"
                                      action="${pageContext.request.contextPath}/booking/cancel/${booking.id}">
                                    <button type="submit">Cancel</button>
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </table>

        </c:when>

        <c:otherwise>
            <p>You have not made any bookings yet.</p>
        </c:otherwise>
    </c:choose>

    <br>

    <a href="${pageContext.request.contextPath}/dashboard">
        Back to Dashboard
    </a>
</body>
</html>
