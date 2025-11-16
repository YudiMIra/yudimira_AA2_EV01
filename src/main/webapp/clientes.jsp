<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="models.Cliente" %>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Clientes</title>

<style>
    body {
        font-family: Arial, Helvetica, sans-serif;
        background: #f5f7fa;
        margin: 0;
        padding: 30px;
        color: #333;
    }

    .container {
        width: 80%;
        margin: 0 auto;
    }

    h2 {
        text-align: center;
        color: #2c3e50;
        margin-top: 0;
    }

    /* ALERTAS */
    .alert-success {
        background: #d4edda;
        color: #155724;
        padding: 12px;
        border-radius: 6px;
        border: 1px solid #c3e6cb;
        margin-bottom: 15px;
        font-weight: bold;
    }

    .alert-danger {
        background: #f8d7da;
        color: #721c24;
        padding: 12px;
        border-radius: 6px;
        border: 1px solid #f5c6cb;
        margin-bottom: 15px;
        font-weight: bold;
    }

    /* TABLA */
    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 20px;
        background: white;
        box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        border-radius: 8px;
        overflow: hidden;
    }

    th {
        background: #34495e;
        color: white;
        padding: 12px;
        text-align: left;
    }

    td {
        padding: 12px;
        border-bottom: 1px solid #eaeaea;
    }

    tr:hover { background: #f1f1f1; }

    /* BOTÓN NUEVO */
    .btn {
        padding: 8px 15px;
        background: #3498db;
        color: white;
        text-decoration: none;
        border-radius: 6px;
        display: inline-block;
        margin-bottom: 15px;
    }
    .btn:hover { background: #2773a5; }

    /* BOTÓN EDITAR - diseño moderno gris oscuro */
    .btn-edit {
        background: #555;
        color: white;
        padding: 6px 14px;
        border-radius: 6px;
        text-decoration: none;
        font-size: 14px;
        margin-right: 6px;
    }
    .btn-edit:hover {
        background: #333;
    }

    /* BOTÓN ELIMINAR - moderno gris con borde rojo suave */
    .btn-delete {
        background: #eee;
        color: #e74c3c;
        padding: 6px 14px;
        border-radius: 6px;
        text-decoration: none;
        font-size: 14px;
        border: 1px solid #e74c3c;
    }
    .btn-delete:hover {
        background: #e74c3c;
        color: white;
    }

    /* VOLVER */
    .back-btn {
        padding: 8px 15px;
        background: #aaa;
        color: white;
        text-decoration: none;
        border-radius: 6px;
        display: inline-block;
        margin-top: 20px;
    }
    .back-btn:hover { background: #888; }
</style>

</head>
<body>

<div class="container">

    <h2>Lista de Clientes</h2>

    <% if (session.getAttribute("mensaje") != null) { %>
        <div class="alert-success">
            <%= session.getAttribute("mensaje") %>
        </div>
        <% session.removeAttribute("mensaje"); %>
    <% } %>

    <% if (session.getAttribute("mensajeError") != null) { %>
        <div class="alert-danger">
            <%= session.getAttribute("mensajeError") %>
        </div>
        <% session.removeAttribute("mensajeError"); %>
    <% } %>

    <!-- BOTÓN NUEVO CLIENTE -->
    <a class="btn" href="formularioCliente.jsp">+ Nuevo cliente</a>

    <table>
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
            List<Cliente> lista = (List<Cliente>) request.getAttribute("listaClientes");

            if (lista != null && !lista.isEmpty()) {
                for (Cliente c : lista) {
        %>
            <tr>
                <td><%= c.getId() %></td>
                <td><%= c.getNombre() %></td>
                <td><%= c.getCorreo() %></td>
                <td><%= c.getTelefono() %></td>

                <td>
                    <a class="btn-edit" href="editarCliente?id=<%= c.getId() %>">
                        Editar
                    </a>

                    <a class="btn-delete" 
                       onclick="return confirm('¿Eliminar este cliente?')"
                       href="eliminarCliente?id=<%= c.getId() %>">
                        Eliminar
                    </a>
                </td>
            </tr>
        <% 
                }
            } else {
        %>
            <tr>
                <td colspan="5" style="text-align:center; color:#888;">
                    No hay clientes registrados
                </td>
            </tr>
        <% } %>
        </tbody>

    </table>

    <a class="back-btn" href="index.html">⬅ Volver al inicio</a>

</div>

</body>
</html>
