<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Agregar Artista</title>
</head>
<body>
    <h1>Agregar Artista</h1>
    <form:form action="/artistas/procesa/agregar" method="POST" modelAttribute="artista">
        <div>
            <form:label path="nombre">Nombre: </form:label>
            <form:input path="nombre" type="text"></form:input>
            <form:errors path="nombre"/>
        </div>
        <div>
            <form:label path="apellido">Apellido: </form:label>
            <form:input path="apellido" type="text"></form:input>
            <form:errors path="apellido"/>
        </div>
        <div>
            <form:label path="bio">Biografia:</form:label>
            <div>
                <form:textarea path="bio"></form:textarea>
                <form:errors path="bio"/>
            </div>
        </div>
        <button>
            Añadir artista
        </button>
    </form:form>
    <form action="/artistas" method="get">
        <button>Volver</button>
    </form>
    <!-- titulo, artista, album, genero, idioma -->
</body>
</html>