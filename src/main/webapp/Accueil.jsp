<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="Classes.Article" %>
<%@ page import="java.io.PrintWriter" %>
<%@ page import="java.io.StringWriter" %>

<%
    if (session.getAttribute("id") == null) {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Accueil</title>
    <link rel="stylesheet" type="text/css" href="styles.css">
</head>
<body>
<%
    String alertMessage = (String) request.getAttribute("alertMessage");
    if (alertMessage != null && !alertMessage.isEmpty()) {
%>
    <script type="text/javascript">
        alert("<%= alertMessage %>");
    </script>
<%
    }
%>
<header>
    <div class="info">
        <c:if test="${not empty sessionScope.id}">
            <div class="username">${sessionScope.username}</div>
        </c:if>
    </div>
    <div class="dashbord">
        <a class="link" href="Accueil">{ Vendre }</a>
    </div>
    <nav class="navigation">
            <form action="Search" method="get">
                <input type="text" class="search-bar" name="Search" placeholder="Search...">
                <button type="submit" class="search-icon">🔍</button>
            </form>
        <a href="Deconnecter" class="nav-item" onclick="return confirm('Êtes-vous sûr de vouloir vous déconnecter ?');">Se Déconnecter</a>
    </nav>
</header>
<% ArrayList<Article> lista = (ArrayList<Article>) request.getAttribute("result");
if(lista !=null){ %>
<div class="list">
    <h2>Result</h2>
    <table>
        <thead>
        <tr>
            <th class="row">Nom d'article</th>
            <th class="row">Taille</th>
            <th class="row">Quantite dans Stock</th>
            <th class="row">Quantite</th>
            <th class="row">Prix</th>
            <th class="row">Action</th>
        </tr>
        </thead>
        <tbody>
        <% for(Article Article : lista) {%>
        <form action="Vendre" method="get">
            <tr>
                <td class="row"><%= Article.getNom() %></td>
                <td class="row"><%= Article.getTaille() %></td>
                <td class="row"><%= Article.getQuantite() %></td>
                <td class="row"><input class="input" type="number" name="quantite" value="1"></td>
                <td class="row"><%= Article.getPrix() + " DA" %></td>
                <td class="row">
                    <input type="hidden" name="id" value="<%= Article.getId() %>">
                    <input type="hidden" name="nom" value="<%= Article.getNom() %>">
                    <input type="hidden" name="taille" value="<%= Article.getTaille() %>">
                    <input type="hidden" name="prix" value="<%= Article.getPrix() %>">
                    <button class="vnd" type="submit" onclick="return confirm('Es-tu sûr de vouloir Vendre ce Article ?');">Vendre</button>
                </td>
            </tr>
        </form>
        <% } %>
        </tbody>
    </table>
</div>
<% }
ArrayList<Article> list = (ArrayList<Article>) request.getAttribute("Articles");
if(list != null){ %>
<div class="list">
    <h2>List des Articles</h2>
    <table>
        <thead>
        <tr>
            <th class="row">Nom d'article</th>
            <th class="row">Taille</th>
            <th class="row">Quantite dans Stock</th>
            <th class="row">Quantite</th>
            <th class="row">Prix</th>
            <th class="row">Action</th>
        </tr>
        </thead>
        <tbody>
        <%
			for(Article article : list) {
		%>
        <form action="Vendre" method="get">
            <tr>
                <td class="row"><%= article.getNom() %></td>
                <td class="row"><%= article.getTaille() %></td>
                <td class="row"><%= article.getQuantite() %></td>
                <td class="row"><input class="input" type="number" name="quantite" value="1"></td>
                <td class="row"><%= article.getPrix() + " DA" %></td>
                <td class="row">
                    <input type="hidden" name="id" value="<%= article.getId() %>">
                    <input type="hidden" name="nom" value="<%= article.getNom() %>">
                    <input type="hidden" name="taille" value="<%= article.getTaille() %>">
                    <input type="hidden" name="prix" value="<%= article.getPrix() %>">
                    <button class="vnd" type="submit" onclick="return confirm('Es-tu sûr de vouloir Vendre ce Article ?');">Vendre</button>
                </td>
            </tr>
        </form>
        <% }%>
        </tbody>
    </table>
</div>
<% } %>
</body>
</html>