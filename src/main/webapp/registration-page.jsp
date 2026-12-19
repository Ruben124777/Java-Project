<%--
  Created by IntelliJ IDEA.
  User: Ruben
  Date: 12/17/2026
  Time: 4:23 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Registration</title>
  </head>
  <body>
  <h1>Home Page</h1>
  <form action="/register" method="POST">
   name: <input type="text" name="name" placeholder="name"><br><br>
   surname: <input type="text" name="surname" placeholder="surname"><br><br>
   year: <input type="number" name="year" placeholder="year"><br><br>
   email: <input type="text" name="email" placeholder="email"><br><br>
   password: <input type="password" name="password" placeholder="Password"><br><br>
   <input type="Submit" name="Submit">
  </form>
  </body>
</html>
