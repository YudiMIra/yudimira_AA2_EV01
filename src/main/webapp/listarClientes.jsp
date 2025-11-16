<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, models.Cliente" %>

<!DOCTYPE html>
<html>
<head>
    <title>Lista de Clientes</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"/>
</head>

<body class="container mt-4">

<h2 class="mb-3">Listado de Clientes</h2>

<!-- Mostrar mensajes -->
<%
    if (session.getAttribute("mensaje") != null) {
%>
        <div class="alert alert-success">
            <%= session.getAttribute("mensaje") %>
        </div>
<%
        session.removeAttribute("mensaje");
    }

    if (session.getAttribute("error") != null) {
%>
        <div class="alert alert-danger">
            <%= session.getAttribute("error") %>
        </div>
<%
        session.removeAttribute("error");
    }
%>

<!-- Botón para agregar nuevo cliente -->
<a href="formularioCliente.jsp" class="btn btn-primary mb-3">Agregar Cliente</a>

<%
    List<Cliente> lista = (List<Cliente>) request.getAttribute("listaClientes");
%>

<table class="table table-striped">
    <thead>
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Correo</th>
        <th>Teléfono</th>
        <th>Acciones</th>
    </tr>
    </thead>

    <tbody>
    <% 
        if (lista != null && !lista.isEmpty()) {
            for (Cliente c : lista) {
    %>
                <tr>
                    <td><%= c.getId() %></td>
                    <td><%= c.getNombre() %></td>
                    <td><%= c.getCorreo() %></td>
                    <td><%= c.getTelefono() %></td>

                    <td>
                        <!-- Botón Editar -->
                        <a href="editarCliente?id=<%= c.getId() %>"
                           class="btn btn-warning btn-sm">Editar</a>

                        <!-- Botón Eliminar -->
                        <a href="eliminarCliente?id=<%= c.getId() %>"
                           onclick="return confirm('¿Seguro que deseas eliminar este cliente?')"
                           class="btn btn-danger btn-sm">Eliminar</a>
                    </td>
                </tr>
    <% 
            }
        } else {
    %>
            <tr>
                <td colspan="5" class="text-center">No hay clientes registrados</td>
            </tr>
    <% 
        }
    %>
    </tbody>

</table>

</body>
</html>
