<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<% if(session.getAttribute("id") !=null){ %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashbord</title>
<style>
header {
        background-color: #fff;
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 10px 15px;
    }
.logo {
        font-size: 24px;
        font-weight: bold;
        text-decoration: none;
        color: #333;
    }

    h2{
        text-align: center;
    }

    .navigation {
        display: flex;
        align-items: center;
    }

    .nav-item,.admin {
        margin: 10px;
        text-decoration: none;
        color: #555;
        font-size: 18px;
        padding: 5px;
        cursor: pointer;
    }

    .admin{
            color: #333;
    }

    .nav-item:hover,.admin:hover {
        color: #ff0000;
    }

    .dashbord{
        color: #f01;
        font-size: 18px;
        position: relative;
    }
    .link{
        text-decoration: none;
        color: #f01;
    }
    .link:hover{
    	opacity: .6;
    	font-size: 26px;
    }
    .link:active{
    	opacity: .9;
    }
.username{
	text-transform: uppercase;
	font-size: 26px;
	cursor: pointer;
}
.username:hover{
    	opacity: .6;
    	font-size: 36px;
    }
.box{
	background: #fff;
	display: flex;
	justify-content: center;
	align-items: center;
}

*{
	font-family: sans-serif;
	box-sizing: border-box;
}

.box{
	width: 1000px;
	border: 2px solid #ccc;
	padding: 50px;
	background: #fff;
	border-radius: 15px;
	margin-left: 20%;
	margin-top: 10%;
}
.title{
	position: absolute;
	text-align: center;
	margin-top: -9.5%;
	padding: 10px;
}

.Vendeurs,.Articles,.ArticlesV{
	color: #111;
	text-align: center;
	display: block;
	border: 2px solid #ccc;
	width: 30%;
	padding: 10px;
	margin: 15px;
	border-radius: 15px;
	font-size: 22px;

}
</style>
</head>
<body>
<header>
    <div class="info">
    <% if(session.getAttribute("id") != null){ %>
        <%= "<div class='username'>"+session.getAttribute("username")+"</div>" %>
    <% }else{request.getRequestDispatcher("/login.jsp").forward(request, response); }%>
    </div>
    <div class="dashbord">
        <h2><a class="link" href="dashbord">{ Dashbord }</a></h2>
    </div>
    <nav class="navigation">
        <a href="vendeurs" class="nav-item">Vendeurs</a>
        <a href="Articles" class="nav-item">Articles</a>
        <a href="ArVendus" class="nav-item">Articles vendus</a>
        <a href="Deconnecter" class="nav-item" onclick="return confirm('Êtes-vous sûr de vouloir vous déconnecter ?');">Se Déconnecter</a>
    </nav>
</header>


<div class="body">
	<div class="box"><h2 class="title">Global Information</h2>
	<div class="Vendeurs"><a class="link" href="vendeurs"><p>Vendeurs</p>
	<%= request.getAttribute("vendeurs") %>
</a>
</div>
	<div class="Articles"><a class="link" href="Articles"><p>Articles</p>
	<%= request.getAttribute("articles") %></a></div>
	
	<div class="ArticlesV"><a class="link" href="ArVendus"><p>Articles vendus</p>
	<%= request.getAttribute("articleV") %></a></div>
	</div>
	</div>
</body>
</html>
<% }else{request.getRequestDispatcher("/login.jsp").forward(request, response);} %>