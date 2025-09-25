<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Canciones</title>
</head>
<body>
    <c:forEach var="artista" items="${artistas}">
        <div>
            <a href="/artistas/detalle/${artista.id}">${artista.nombre} ${artista.apellido}</a>
        </div>
    </c:forEach>
    <form action="/artistas/formulario/agregar" method="GET">
        <button>Añadir artista</button>
    </form>
    <a href="/canciones">Ir a canciones</a>
</body>
</html>