<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Register</title>
    <link rel="stylesheet" href="<c:url value='/css/main.css' />">
</head>
<body class="form-body">
<div class="form-container">
    <h2>Create Account</h2>
    <form:form action="/register" modelAttribute="user" method="post">
        <div class="form-group">
            <form:label path="username">Username</form:label>
            <form:input path="username" required="true" />
        </div>
        <div class="form-group">
            <form:label path="email">Email</form:label>
            <form:input path="email" type="email" required="true" />
        </div>
        <div class="form-group">
            <form:label path="password">Password</form:label>
            <form:password path="password" required="true" />
        </div>
        <button type="submit" class="btn btn-primary">Register</button>
    </form:form>
    <div class="extra-links">
        <p>Already registered? <a href="<c:url value='/login' />">Login here</a></p>
    </div>
</div>
</body>
</html>