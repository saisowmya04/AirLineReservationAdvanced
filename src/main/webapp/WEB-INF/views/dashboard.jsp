
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Dashboard</title>
</head>
<body>
    <h1>Welcome, ${user.name}!</h1>

    <h3>Airline Reservation Dashboard</h3>

    <p>
        <a href="${pageContext.request.contextPath}/search-flights">
            Search Flights
        </a>
    </p>

    <p>
        <a href="${pageContext.request.contextPath}/my-bookings">
            My Bookings
        </a>
    </p>

    <p>
        <a href="${pageContext.request.contextPath}/logout">
            Logout
        </a>
    </p>
</body>
</html>
