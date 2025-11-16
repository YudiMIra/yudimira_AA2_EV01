<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!--
    Página JSP que contiene el formulario para registrar un nuevo cliente.
    Se envía la información al servlet CrearCliente por método POST.
    Autor: Yudi Mira
-->

<!DOCTYPE html>
<html>
<head>
    <title>Registrar Cliente</title>

    <!-- Estilos con Bootstrap 5 -->
    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
        rel="stylesheet">

</head>
<body class="bg-light">

<div class="container mt-5">

    <!-- Tarjeta principal del formulario -->
    <div class="card shadow-lg p-4">
        <h2 class="text-center mb-4 text-primary">Registrar Cliente</h2>

        <!-- Formulario que envía los datos al servlet CrearCliente -->
        <form action="${pageContext.request.contextPath}/crearCliente" method="post">

            <!-- Campo: nombre -->
            <div class="mb-3">
                <label class="form-label">Nombre</label>
                <input type="text" name="nombre" required class="form-control">
            </div>

            <!-- Campo: correo -->
            <div class="mb-3">
                <label class="form-label">Correo</label>
                <input type="email" name="correo" class="form-control">
            </div>

            <!-- Campo: teléfono -->
            <div class="mb-3">
                <label class="form-label">Teléfono</label>
                <input type="text" name="telefono" class="form-control">
            </div>

            <!-- Botón para guardar -->
            <button type="submit" class="btn btn-success w-100">
                Guardar Cliente
            </button>

        </form>

        <!-- Enlace para volver a la lista de clientes -->
        <a href="${pageContext.request.contextPath}/listarClientes"
           class="btn btn-link mt-3 text-decoration-none">
            ← Volver a la lista
        </a>
    </div>

</div>

</body>
</html>
