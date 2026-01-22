
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Principale - Gestion Scolaire</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="main-layout">
        <div class="menu">
            <h3>Menu</h3>
            <ul>
                <li><a href="${pageContext.request.contextPath}/users/list">Utilisateurs</a></li>
                <li><a href="${pageContext.request.contextPath}/students/average">Elèves</a></li>
                <%-- TODO: Add other modules here later --%>
                <li><a href="${pageContext.request.contextPath}/logout">Déconnexion</a></li>
            </ul>
        </div>
        <div class="content">
            <%-- This is where the dynamic content will be loaded --%>
            <c:if test="${empty contentPage}">
                <h2>Bienvenue</h2>
                <p>Sélectionnez une option dans le menu latéral.</p>
            </c:if>
            <c:if test="${not empty contentPage}">
                <jsp:include page="${contentPage}" />
            </c:if>
        </div>
    </div>
</body>
</html>
