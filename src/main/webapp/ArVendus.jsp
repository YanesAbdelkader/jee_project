<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.ArrayList" %>
    <%@ page import="Classes.Article" %>
<% if(session.getAttribute("id") !=null){ %> 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Articles Vendus</title>
<style>
header {
        background-color: #fff;
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 10px 15px;
        font-family: sans-serif;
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
    
.a{
	float: right;
	background: #555;
	padding: 15px 20px;
	color: #fff;
	border-radius: 15px;
	border: none;
	text-decoration: none;
}
.a:hover{
	opacity: .7;
}
.list{
	color: #555;
    padding: 13px;
    width: 99%;
    border: 2px solid #ddd;
    border-radius: 10px;
    text-align: center;
    font-size: 18px;
	margin-top:20px;
	margin-right: 15px;
}
.row{
	border: 2px solid #ddd;
    border-radius: 10px;
	width:310px;
	padding:10px;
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
<div class="list">
		<h2>List des Vendus</h2>
		<table>
            <thead>
                <tr>
                	<th class="row">ID Vendeur</th>
                	<th class="row">Nom</th>
                	<th class="row">Taille</th>
                    <th class="row">Quanite</th>
                    <th class="row">Prix Total</th>
                </tr>
            </thead>
            <tbody>
            <% ArrayList<Article> list=(ArrayList<Article>)request.getAttribute("ArticlesV");
             for (Article vend : list) {%>
             <tr>
            	<td class="row"> <%=  vend.getId() %> </td>
            	<td class="row"> <%=  vend.getNom() %></td>
            	<td class="row"> <%=  vend.getTaille() %></td>
            	<td class="row"> <%=  vend.getQuantite() %></td>
            	<td class="row"> <%=  vend.getPrix()+" DA" %></td>
                </tr>
                <% } %>
            </tbody>
	</div>
</body>
</html>
<% }else{request.getRequestDispatcher("/login.jsp").forward(request, response);} %>