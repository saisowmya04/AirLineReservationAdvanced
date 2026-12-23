
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Airline Reservation System</title>
    <style>
        body {
            font-family: Arial;
            background: #eef3f8;
            text-align: center;
            padding-top: 100px;
        }
        .container {
            background: white;
            width: 450px;
            margin: auto;
            padding: 35px;
            border-radius: 12px;
        }
        a {
            display: inline-block;
            padding: 12px 22px;
            margin: 10px;
            background: #0756a5;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Airline Reservation System</h1>
        <p>Book your flights easily and conveniently.</p>

        <a href="${pageContext.request.contextPath}/register">
            Register
        </a>

        <a href="${pageContext.request.contextPath}/login">
            Login
        </a>
    </div>
</body>
</html>
