<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>${article.title}</title>
    <link rel="stylesheet" href="<c:url value='/css/main.css' />">
</head>
<body>
<div class="container article-detail">
    <c:if test="${article.accessLevel == 'FREE'}">
        <a href="<c:url value='/' />" class="back-link">&larr; Back to Home</a>
    </c:if>
    <c:if test="${article.accessLevel == 'PREMIUM'}">
        <a href="<c:url value='/premium' />" class="back-link">&larr; Back to Premium Articles</a>
    </c:if>

    <h1 class="page-title">${article.title}</h1>
    <p class="content">${article.content}</p>
</div>
</body>
</html>