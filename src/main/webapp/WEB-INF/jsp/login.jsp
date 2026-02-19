<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="<c:url value='/css/main.css' />">
</head>
<body class="form-body">

<div class="form-container">
    <h2>Please sign in</h2>
    <c:if test="${param.error != null}">
        <div class="error-message">
            Invalid username or password.
        </div>
    </c:if>
    <c:if test="${param.logout != null}">
        <div class="error-message" style="color: #004085; background-color: #cce5ff; border-color: #b8daff;">
            You have been logged out.
        </div>
    </c:if>
    <form action="<c:url value='/login' />" method="post">
        <div class="form-group">
            <label for="username">Username</label>
            <input type="text" id="username" name="username" required autofocus>
        </div>
        <div class="form-group">
            <label for="password">Password</label>
            <input type="password" id="password" name="password" required>
        </div>
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
        <button type="submit" class="btn btn-primary">Sign In</button>
    </form>
    <div class="extra-links">
        <p>New user? <a href="<c:url value='/register' />">Please register</a></p>
    </div>
</div>

</body>
</html>