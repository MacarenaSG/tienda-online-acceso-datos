package org.example.dao;

import org.example.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ConsultasDAO {

    public void verPedidosConClienteYProducto() {
        String sql = """
                SELECT 
                    p.id_pedido,
                    c.nombre,
                    c.apellidos,
                    pr.nombre AS producto,
                    dp.cantidad,
                    p.estado,
                    p.fecha_pedido
                FROM detalle_pedido dp
                JOIN pedidos p ON dp.id_pedido = p.id_pedido
                JOIN clientes c ON p.id_cliente = c.id_cliente
                JOIN productos pr ON dp.id_producto = pr.id_producto
                ORDER BY p.id_pedido
                """;

        try {
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            boolean hayResultados = false;

            while (rs.next()) {
                hayResultados = true;

                int idPedido = rs.getInt("id_pedido");
                String nombre = rs.getString("nombre");
                String apellidos = rs.getString("apellidos");
                String producto = rs.getString("producto");
                int cantidad = rs.getInt("cantidad");
                String estado = rs.getString("estado");
                String fechaPedido = rs.getString("fecha_pedido");

                System.out.println("Pedido: " + idPedido +
                        " | Cliente: " + nombre + " " + apellidos +
                        " | Producto: " + producto +
                        " | Cantidad: " + cantidad +
                        " | Estado: " + estado +
                        " | Fecha: " + fechaPedido);
            }

            if (!hayResultados) {
                System.out.println("No hay pedidos para mostrar.");
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<String> obtenerCategorias() {
        List<String> categorias = new ArrayList<>();
        String sql = "SELECT DISTINCT categoria FROM productos ORDER BY categoria";

        try {
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                categorias.add(rs.getString("categoria"));
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return categorias;
    }

    public void buscarProductosPorCategoria(String categoria) {
        String sql = "SELECT * FROM productos WHERE categoria = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, categoria);

            ResultSet rs = ps.executeQuery();

            boolean hayResultados = false;

            while (rs.next()) {
                hayResultados = true;

                int idProducto = rs.getInt("id_producto");
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
                String categoriaProducto = rs.getString("categoria");

                System.out.println("ID: " + idProducto +
                        " | Nombre: " + nombre +
                        " | Precio: " + precio +
                        " | Stock: " + stock +
                        " | Categoria: " + categoriaProducto);
            }

            if (!hayResultados) {
                System.out.println("No se encontraron productos de esa categoria.");
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void contarPedidosPorCliente() {
        String sql = """
                SELECT 
                    c.id_cliente,
                    c.nombre,
                    c.apellidos,
                    COUNT(p.id_pedido) AS total_pedidos
                FROM clientes c
                JOIN pedidos p ON c.id_cliente = p.id_cliente
                GROUP BY c.id_cliente, c.nombre, c.apellidos
                ORDER BY total_pedidos DESC
                """;

        try {
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            boolean hayResultados = false;

            while (rs.next()) {
                hayResultados = true;

                int idCliente = rs.getInt("id_cliente");
                String nombre = rs.getString("nombre");
                String apellidos = rs.getString("apellidos");
                int totalPedidos = rs.getInt("total_pedidos");

                System.out.println("ID Cliente: " + idCliente +
                        " | Nombre: " + nombre + " " + apellidos +
                        " | Total pedidos: " + totalPedidos);
            }

            if (!hayResultados) {
                System.out.println("No hay pedidos registrados.");
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void mostrarProductosConPocoStock() {
        String sql = """
                SELECT *
                FROM productos
                WHERE stock < 10
                ORDER BY stock ASC
                """;

        try {
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            boolean hayResultados = false;

            while (rs.next()) {
                hayResultados = true;

                int idProducto = rs.getInt("id_producto");
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
                String categoria = rs.getString("categoria");

                System.out.println("ID: " + idProducto +
                        " | Nombre: " + nombre +
                        " | Precio: " + precio +
                        " | Stock: " + stock +
                        " | Categoria: " + categoria);
            }

            if (!hayResultados) {
                System.out.println("No hay productos con poco stock.");
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void buscarProductosConFiltros(String categoria, double precioMaximo, int stockMinimo) {
        String sql = """
            SELECT *
            FROM productos
            WHERE categoria = ?
              AND precio <= ?
              AND stock >= ?
            ORDER BY precio ASC
            """;

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, categoria);
            ps.setDouble(2, precioMaximo);
            ps.setInt(3, stockMinimo);

            ResultSet rs = ps.executeQuery();

            boolean hayResultados = false;

            while (rs.next()) {
                hayResultados = true;

                int idProducto = rs.getInt("id_producto");
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
                String categoriaProducto = rs.getString("categoria");

                System.out.println("ID: " + idProducto +
                        " | Nombre: " + nombre +
                        " | Precio: " + precio +
                        " | Stock: " + stock +
                        " | Categoria: " + categoriaProducto);
            }

            if (!hayResultados) {
                System.out.println("No se encontraron productos con esos filtros.");
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}