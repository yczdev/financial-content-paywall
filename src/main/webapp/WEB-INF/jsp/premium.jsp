<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Premium Content</title>
    <link rel="stylesheet" href="<c:url value='/css/main.css' />">
</head>
<body>
<div class="container">
    <a href="<c:url value='/' />" class="back-link">&larr; Back to Home</a>
    <h1 class="page-title">Premium Financial Data</h1>
    <h2>Exclusive Articles</h2>
    <c:if test="${empty premiumArticles}">
        <p>No premium articles available at the moment.</p>
    </c:if>
    <c:forEach var="article" items="${premiumArticles}">
        <a href="<c:url value='/article/${article.id}' />" class="article-card-link">
            <div class="article-card">
                <h3>${article.title}</h3>
                <c:choose>
                    <c:when test="${article.content.length() > 200}">
                        <p>${article.content.substring(0, 200)}...</p>
                    </c:when>
                    <c:otherwise>
                        <p>${article.content}</p>
                    </c:otherwise>
                </c:choose>
            </div>
        </a>
    </c:forEach>
</div>
</body>
</html>