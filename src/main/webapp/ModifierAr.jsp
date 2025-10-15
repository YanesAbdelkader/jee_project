<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="Classes.Article" %>
<% if(session.getAttribute("id") !=null){ %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modifier Article</title>
</head>
<style type="text/css">
*{
	font-family: sans-serif;
}
.mod{
	display: flex;
	align-items: center;
	justify-content: center;
	margin:5%;
	}
.form{
	display: flex;
	width: 750px;
	border: 2px solid #ccc;
	padding: 30px;
	background: #fff;
	border-radius: 15px;
	flex-direction: column;
	margin-left: 30%;
	margin-top:3%;
	margin-bottom:3%;
}
h1{
	text-align: center;
	margin-bottom: 40px;
}
.input{
	display: block;
	border: 2px solid #ccc;
	width: 95%;
	padding: 15px;
	margin: 10px auto;
	border-radius: 10px;
	text-align: left;
	font-size: 20px;
	padding-bottom: 30px;
}
label{
	color: #666;
	font-size: 26px;
	padding: 10px;
}
.btn{
	text-decoration: blink;
	border-radius: 30px;
	background: #999;
	color: #fff;
    width: 40%;
    margin-left: 60%;
    font-size: 22px;
    padding: 10px;
    border: 2px solid #888;
}
.btn:hover{
	opacity: .8;
	font-size: 24px;
}
.btn:active{
	opacity: .5;
}
a{
	color: #fff;
	text-decoration: none;
	border-radius: 30px;
	background: #999;
	font-size: 22px;
    padding: 10px;
    border: 2px solid #888;
    width: 40%;
    text-align: center;
}
a:hover{
	opacity: .6;
	font-size: 24px;
}
a:active{
	opacity: .9;
}
.click{
display:flex;
	align-items: center;
	justify-content: center;
}
</style>
<body>
<% Article article = (Article)request.getAttribute("Article"); %>
	<form class="form" action="ModifierArServlet" method="get">
		<h1>Modifier Article</h1>
		<label for="nom">Nom d'Article :</label>
		<input class="input" type="text" name="nom" value="<%= article.getNom() %>" required>
		<label for="taille">Taille :</label>
		<input class="input" type="text" name="taille" value="<%= article.getTaille() %>" required >
		<label for="quantite">Quantité on Stock :</label>
		<input class="input" type="number" name="quantite" value="<%= article.getQuantite() %>" required>
		<label for="prix">Prix :</label>
		<input class="input" type="number" name="prix" value="<%= article.getPrix() %>" required >
		<input type="hidden" name="id" value="<%= article.getId() %>">
		<div class="click"><button class="btn" type="submit">Modifier</button>
		<a href="Articles">Annuler</a></div>
	</form>
</body>
</html>
<% }else{request.getRequestDispatcher("/login.jsp").forward(request, response);} %>