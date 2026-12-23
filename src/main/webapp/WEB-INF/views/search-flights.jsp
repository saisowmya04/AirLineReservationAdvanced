
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Search Flights</title>
</head>
<body>
    <h2>Search Available Flights</h2>

    <p style="color:red">${error}</p>

    <form action="${pageContext.request.contextPath}/flights/search"
          method="post">

        <label>Source:</label><br>
        <input type="text" name="source" required><br><br>

        <label>Destination:</label><br>
        <input type="text" name="destination" required><br><br>

        <label>Departure Date and Time:</label><br>
        <input type="datetime-local"
               name="departureTime" required><br><br>

        <button type="submit">Search Flights</button>
    </form>

    <br>

    <a href="${pageContext.request.contextPath}/dashboard">
        Back to Dashboard
    </a>
</body>
</html>
