<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Registration</title>
</head>
<body>

    <h1>User Registration</h1>

    <form action="${pageContext.request.contextPath}/register"
          method="post">

        Name:
        <input type="text" name="name" required>
        <br><br>

        Email:
        <input type="email" name="email" required>
        <br><br>

        Password:
        <input type="password" name="password" required>
        <br><br>

        <button type="submit">Register</button>

    </form>

</body>
</html>