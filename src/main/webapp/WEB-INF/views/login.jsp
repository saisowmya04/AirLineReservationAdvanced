
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Airline Login</title>
</head>
<body>

    <h2>User Login</h2>

    <p style="color:red">${error}</p>
    <p style="color:green">${success}</p>

    <form action="${pageContext.request.contextPath}/login"
          method="post">

        <label>Email:</label>
        <input type="email" name="email" required>

        <br><br>

        <label>Password:</label>
        <input type="password" name="password" required>

        <br><br>

        <button type="submit">Login</button>

    </form>

</body>
</html>
