<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<div class="content-header">
    <h2>Calcul de la Moyenne</h2>
</div>

<div class="placeholder-content">
    <p>Cette page est en cours de développement. Pour l'instant, le calcul de la moyenne n'est pas opérationnel car les données des élèves ne sont pas encore gérées.</p>
    <p>Imaginez ici un formulaire pour sélectionner un élève et afficher sa moyenne.</p>

    <div class="form-container-disabled">
        <form>
            <div class="form-group">
                <label for="student">Sélectionner un élève</label>
                <select id="student" name="student" disabled>
                    <option>Élève Prénom NOM</option>
                </select>
            </div>
            <div class="form-group">
                <button type="button" disabled>Calculer la moyenne</button>
            </div>
        </form>
    </div>
</div>
