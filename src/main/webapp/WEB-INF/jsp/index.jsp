<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<html>
<head>
    <title>Financial Data Portal</title>
    <link rel="stylesheet" href="<c:url value='/css/main.css' />">
</head>
<body>
<nav class="navbar">
    <div>
        <a href="<c:url value='/' />">Home</a>
        <sec:authorize access="hasAuthority('ROLE_SUBSCRIBER')">
            <a href="<c:url value='/premium' />">Premium Content</a>
        </sec:authorize>
    </div>
    <div class="user-actions">
        <sec:authorize access="isAnonymous()">
            <a href="<c:url value='/login' />">Login</a>
            <a href="<c:url value='/register' />">Register</a>
        </sec:authorize>
        <sec:authorize access="isAuthenticated()">
            <span class="welcome-msg">Welcome, <sec:authentication property="principal.username"/></span>
            <sec:authorize access="!hasAuthority('ROLE_SUBSCRIBER')">
                <form action="<c:url value='/subscribe' />" method="post" style="display:inline;">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                    <button type="submit" class="btn btn-success">Subscribe Now</button>
                </form>
            </sec:authorize>
            <form action="<c:url value='/logout' />" method="post" style="display:inline;">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                <button type="submit" class="btn btn-danger">Logout</button>
            </form>
        </sec:authorize>
    </div>
</nav>

<div class="container">
    <h1 class="page-title">Welcome to the Financial Data Portal</h1>
    <h2>Free Articles</h2>

    <c:if test="${empty freeArticles}">
        <p>No free articles available at the moment.</p>
    </c:if>

    <c:forEach var="article" items="${freeArticles}">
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