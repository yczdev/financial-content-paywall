<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Payment Successful</title>
    <link rel="stylesheet" href="<c:url value='/css/main.css' />">
</head>
<body class="form-body">
<div class="payment-success-box">
    <svg class="success-checkmark" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 52 52">
        <circle class="success-checkmark__circle" cx="26" cy="26" r="25" fill="none"/>
        <path class="success-checkmark__check" fill="none" d="M14.1 27.2l7.1 7.2 16.7-16.8"/>
    </svg>

    <h1 style="color: #212529; font-weight: 300; font-size: 2.5rem; margin-bottom: 0.5em;">Thank You!</h1>
    <p style="color: #6c757d; font-size: 1.1rem; margin-bottom: 2em;">Your subscription is now active.</p>

    <a href="<c:url value='/premium' />" class="btn btn-primary">Go to Premium Content</a>
</div>
</body>
</html>