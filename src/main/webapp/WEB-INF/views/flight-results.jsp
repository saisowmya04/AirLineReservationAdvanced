
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Flight Results</title>
</head>
<body>
    <h2>Available Flights</h2>

    <p style="color:red">${error}</p>

    <c:choose>
        <c:when test="${not empty flights}">
            <table border="1" cellpadding="10">
                <tr>
                    <th>Flight Number</th>
                    <th>Airline</th>
                    <th>Source</th>
                    <th>Destination</th>
                    <th>Departure</th>
                    <th>Arrival</th>
                    <th>Price</th>
                    <th>Available Seats</th>
                    <th>Action</th>
                </tr>

                <c:forEach var="flight" items="${flights}">
                    <tr>
                        <td>${flight.flightNumber}</td>
                        <td>${flight.airlineName}</td>
                        <td>${flight.source}</td>
                        <td>${flight.destination}</td>
                        <td>${flight.departureTime}</td>
                        <td>${flight.arrivalTime}</td>
                        <td>${flight.price}</td>
                        <td>${flight.availableSeats}</td>
                        <td>
                            <c:if test="${flight.availableSeats > 0}">
                                <a href="${pageContext.request.contextPath}/booking/${flight.id}">
                                    Book
                                </a>
                            </c:if>
                            <c:if test="${flight.availableSeats <= 0}">
                                Full
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:when>

        <c:otherwise>
            <p>No flights found for your search.</p>
        </c:otherwise>
    </c:choose>

    <br>

    <a href="${pageContext.request.contextPath}/search-flights">
        Search Again
    </a>
</body>
</html>
