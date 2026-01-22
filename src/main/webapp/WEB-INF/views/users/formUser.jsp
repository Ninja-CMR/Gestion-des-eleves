<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<div class="content-header">
    <h2>${requestScope.formTitle}</h2>
</div>

<div class="form-container">
    <%-- Affiche un message d'erreur s'il y en a un --%>
    <c:if test="${not empty requestScope.errorMessage}">
        <p class="error-message">${requestScope.errorMessage}</p>
    </c:if>

    <form action="${requestScope.formAction}" method="post">
        <div class="form-group">
            <label for="nom">Nom :</label>
            <input type="text" id="nom" name="nom" value="${user.nom}" required>
        </div>
        <div class="form-group">
            <label for="prenom">Prénom :</label>
            <input type="text" id="prenom" name="prenom" value="${user.prenom}" required>
        </div>
        <div class="form-group">
            <label for="grade">Grade :</label>
            <input type="text" id="grade" name="grade" value="${user.grade}" required>
        </div>
        <div class="form-group">
            <label for="email">Email :</label>
            <input type="email" id="email" name="email" value="${user.email}" <c:if test="${not empty user.email}">readonly</c:if> required>
            <c:if test="${not empty user.email}">
                <input type="hidden" name="email" value="${user.email}">
            </c:if>
        </div>
        <div class="form-group">
            <label for="password">Mot de passe :</label>
            <input type="password" id="password" name="password" <c:if test="${not empty user.password}">placeholder="Laisser vide pour ne pas changer"</c:if> required>
        </div>
        <div class="form-group">
            <label for="confirmPassword">Confirmer le mot de passe :</label>
            <input type="password" id="confirmPassword" name="confirmPassword" <c:if test="${not empty user.password}">placeholder="Laisser vide pour ne pas changer"</c:if> required>
        </div>
        <div class="form-group">
            <button type="submit">Enregistrer</button>
        </div>
    </form>
</div>
