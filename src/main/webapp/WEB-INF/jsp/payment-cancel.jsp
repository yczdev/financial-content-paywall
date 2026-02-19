<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Payment Canceled</title>
    <link rel="stylesheet" href="<c:url value='/css/main.css' />">
</head>
<body>
<div class="container">
    <div class="message-box message-box-cancel">
        <h1>Payment Canceled</h1>
        <p>Your subscription process was not completed.</p>
        <p><a href="<c:url value='/' />" class="btn btn-primary">Return to Homepage</a></p>
    </div>
</div>
</body>
</html>