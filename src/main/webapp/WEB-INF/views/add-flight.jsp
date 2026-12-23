
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Manage Flight</title>
</head>
<body>
    <h2>
        <c:choose>
            <c:when test="${not empty flight.id}">
                Update Flight
            </c:when>
            <c:otherwise>
                Add New Flight
            </c:otherwise>
        </c:choose>
    </h2>

    <p style="color:red">${error}</p>

    <c:choose>
        <c:when test="${not empty flight.id}">
            <c:set var="formAction"
                   value="/admin/flights/update/${flight.id}"/>
        </c:when>
        <c:otherwise>
            <c:set var="formAction" value="/admin/flights/add"/>
        </c:otherwise>
    </c:choose>

    <form method="post"
          action="${pageContext.request.contextPath}${formAction}">

        <label>Flight Number:</label><br>
        <input type="text" name="flightNumber"
               value="${flight.flightNumber}" required><br><br>

        <label>Airline Name:</label><br>
        <input type="text" name="airlineName"
               value="${flight.airlineName}" required><br><br>

        <label>Source:</label><br>
        <input type="text" name="source"
               value="${flight.source}" required><br><br>

        <label>Destination:</label><br>
        <input type="text" name="destination"
               value="${flight.destination}" required><br><br>

        <label>Departure Time:</label><br>
        <input type="datetime-local" name="departureTime"
               value="${flight.departureTime}" required><br><br>

        <label>Arrival Time:</label><br>
        <input type="datetime-local" name="arrivalTime"
               value="${flight.arrivalTime}" required><br><br>

        <label>Price:</label><br>
        <input type="number" step="0.01" name="price"
               value="${flight.price}" required><br><br>

        <label>Total Seats:</label><br>
        <input type="number" name="totalSeats"
               value="${flight.totalSeats}" min="1" required><br><br>

        <button type="submit">
            <c:choose>
                <c:when test="${not empty flight.id}">
                    Update Flight
                </c:when>
                <c:otherwise>
                    Add Flight
                </c:otherwise>
            </c:choose>
        </button>
    </form>

    <br>

    <a href="${pageContext.request.contextPath}/admin/dashboard">
        Back to Admin Dashboard
    </a>
</body>
</html>
