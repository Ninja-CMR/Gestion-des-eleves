<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<div class="content-header">
    <h2>Liste des Utilisateurs</h2>
    <div class="button-bar">
        <a href="${pageContext.request.contextPath}/users/create">Nouvel utilisateur</a>
    </div>
</div>

<table class="content-table">
    <thead>
        <tr>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Grade</th>
            <th>Email</th>
            <th>Actions</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="user" items="${requestScope.users}">
            <tr>
                <td>${user.nom}</td>
                <td>${user.prenom}</td>
                <td>${user.grade}</td>
                <td>${user.email}</td>
                <td class="actions">
                    <a href="${pageContext.request.contextPath}/users/edit?email=${user.email}">Modifier</a>
                    <a href="${pageContext.request.contextPath}/users/delete?email=${user.email}" class="delete" onclick="return confirm('Êtes-vous sûr de vouloir supprimer cet utilisateur ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>
