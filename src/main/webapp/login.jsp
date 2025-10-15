<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<% if(session.getAttribute("utilisateur") ==null) { %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<style type="text/css">
body {
	background: #fff;
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100hv;
	flex-direction: column;
}

*{
	font-family: sans-serif;
	box-sizing: border-box;
}

.box{
	margin: 10%;
}

form{
	width: 500px;
	border: 2px solid #ccc;
	padding: 30px;
	background: #fff;
	border-radius: 15px;
}

h2{
	text-align: center;
	margin-bottom: 40px;
}

input{
	display: block;
	border: 2px solid #ccc;
	width: 95%;
	padding: 10px;
	margin: 10px auto;
	border-radius: 5px;
}

label{
	color: #888;
	font-size: 18px;
	padding: 10px;
}

button{
	float: right;
	background: #555;
	padding: 10px 15px;
	color: #fff;
	border-radius: 5px;
	margin-right: 10px;
	border: none;
}
button:hover{
	opacity: .7;
}
</style>
</head>
<body>
	<form action="loginServlet" method="get" class="box">
		<h2>Se connecter</h2>
		<label for="username">User name</label>
		<input type="text" name="username" placeholder="entre votre username"><br>
		<label for="password">Password</label>
		<input type="password" name="password" placeholder="entre votre password"><br>
		<button type="submit">se connecter</button>
	</form>
</body>
</html>
<% }else{request.getRequestDispatcher("/loginServlet").forward(request, response);} %>