<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="models.Cliente" %>

<%
    Cliente c = (Cliente) request.getAttribute("cliente");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Editar Cliente</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow-lg p-4">
        <h2 class="text-center mb-4 text-warning">Editar Cliente</h2>

        <form action="${pageContext.request.contextPath}/actualizarCliente" method="post">

            <input type="hidden" name="id" value="<%= c.getId() %>">

            <div class="mb-3">
                <label class="form-label">Nombre</label>
                <input type="text" name="nombre" class="form-control" value="<%= c.getNombre() %>" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Correo</label>
                <input type="email" name="correo" class="form-control" value="<%= c.getCorreo() %>">
            </div>

            <div class="mb-3">
                <label class="form-label">Teléfono</label>
                <input type="text" name="telefono" class="form-control" value="<%= c.getTelefono() %>">
            </div>

            <button type="submit" class="btn btn-warning w-100">Actualizar</button>

        </form>

        <a href="${pageContext.request.contextPath}/listarClientes" 
           class="btn btn-link mt-3">
           ← Volver a la lista
        </a>
    </div>

</div>

</body>
</html>
