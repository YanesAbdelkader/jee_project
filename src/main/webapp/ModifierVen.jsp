<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="Classes.Vendeur" %>
<% if(session.getAttribute("id") !=null){ %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modifier Vendeur</title>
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
<% Vendeur vendeur = (Vendeur)request.getAttribute("Vendeur"); %>
	<form class="form" action="ModifierVenServlet" method="get">
		<h1>Modifier Vendeur</h1>
		<label for="nom">Nom d'Vendeur :</label>
		<input class="input" type="text" name="nom" value="<%= vendeur.getNom() %>" required>
		<label for="prenom">Prenom :</label>
		<input class="input" type="text" name="prenom" value="<%= vendeur.getPrenom() %>" required >
		<label for="username">Username :</label>
		<input class="input" type="text" name="username" value="<%= vendeur.getUsername() %>" required>
		<label for="password">Password :</label>
		<input class="input" type="text" name="password" value="<%= vendeur.getPassword() %>" required >
		<input type="hidden" name="id" value="<%= vendeur.getId() %>">
		<div class="click"><button class="btn" type="submit">Modifier</button>
		<a href="vendeurs">Annuler</a></div>
	</form>
</body>
</html>
<% }else{request.getRequestDispatcher("/login.jsp").forward(request, response);} %>