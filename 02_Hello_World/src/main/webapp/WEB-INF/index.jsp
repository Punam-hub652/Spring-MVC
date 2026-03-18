<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome to Spring MVC</title>

</head>
<body>
  <h1>Welcome to Spring MVC</h1>
  <h2>All employees </h2>
  <br>
  <c:forEach var="c" items="${allemployees}">
     ${c.firstName}
     <br>
      ${c.lastName}
     <br>
     ${c.salary}
     <br>
  </c:forEach>
  
</body>
</html>