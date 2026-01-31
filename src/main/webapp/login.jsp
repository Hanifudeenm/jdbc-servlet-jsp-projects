<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f2f2f2;
        }
        .box {
            width: 300px;
            margin: 120px auto;
            padding: 20px;
            background: white;
            border-radius: 5px;
            box-shadow: 0 0 8px gray;
        }
        input, button {
            width: 100%;
            padding: 8px;
            margin-top: 10px;
        }
        button {
            background-color: blue;
            color: white;
            border: none;
        }
        .error {
            color: red;
            text-align: center;
            margin-top: 10px;
        }
    </style>
</head>

<body>

<div class="box">
    <h3 align="center">Login</h3>

    <form action="loginhere" method="post">
        <input type="text" name="username" placeholder="Username">
        <input type="password" name="password" placeholder="Password">
        <button type="submit">Login</button>
    </form>

    <%-- Error message --%>
    <%
        if ("1".equals(request.getParameter("error"))) {
    %>
        <div class="error">Invalid Username or Password</div>
    <%
        }
    %>
</div>

</body>
</html>
