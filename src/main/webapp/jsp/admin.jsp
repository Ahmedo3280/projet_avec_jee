<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h2>Ajouter une salle</h2>

<form action="../salle" method="post">
    <input type="text" name="nom" placeholder="Nom de la salle" required>
    <input type="number" name="capacite" placeholder="Capacité" required>
    <input type="text" name="type" placeholder="Type" required>
    <input type="number" step="0.1" name="prix" placeholder="Prix / heure" required>
    <input type="text" name="localisation" placeholder="Localisation">
    <button type="submit">Ajouter</button>
</form>

<hr>

<h3>Liste des salles</h3>
<ul>
<%
    for (model.Salle s : store.DataStore.salles) {
%>
    <li>
        <%= s.getNom() %> | Capacité: <%= s.getCapacite() %>
    </li>
<%
    }
%>
</ul>

</body>
</html>