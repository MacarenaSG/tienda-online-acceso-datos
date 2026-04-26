package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Pedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public int insertarPedido(Pedido pedido) {
        String sql = "INSERT INTO pedidos(id_cliente, estado) VALUES (?,?)";
        int idGenerado = -1;

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, pedido.getIdCliente());
            ps.setString(2, pedido.getEstado());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                idGenerado = rs.getInt(1);
            }

            rs.close();
            ps.close();
            conn.close();

            System.out.println("Pedido insertado con exito. ID generado: " + idGenerado);

        } catch (SQLException e) {
            System.out.println("No se pudo crear el pedido. Comprueba que el ID del cliente exista.");
        }

        return idGenerado;
    }

    public List<Pedido> consultarPedidos() {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedidos";

        try {
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Pedido pedido = new Pedido(
                        rs.getInt("id_pedido"),
                        rs.getInt("id_cliente"),
                        rs.getString("fecha_pedido"),
                        rs.getString("estado")
                );
                pedidos.add(pedido);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return pedidos;
    }

    public boolean existePedido(int idPedido) {
        String sql = "SELECT 1 FROM pedidos WHERE id_pedido = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idPedido);

            ResultSet rs = ps.executeQuery();
            boolean existe = rs.next();

            rs.close();
            ps.close();
            conn.close();

            return existe;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizarEstado(int idPedido, String estado) {
        String sql = "UPDATE pedidos SET estado = ? WHERE id_pedido = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, estado);
            ps.setInt(2, idPedido);

            int filasAfectadas = ps.executeUpdate();

            ps.close();
            conn.close();

            if (filasAfectadas > 0) {
                System.out.println("Estado del pedido actualizado con exito");
                return true;
            } else {
                System.out.println("ID no encontrado");
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void mostrarPedidosConCliente() {
        String sql = """
            SELECT 
                p.id_pedido,
                c.nombre,
                c.apellidos,
                p.estado,
                p.fecha_pedido
            FROM pedidos p
            JOIN clientes c ON p.id_cliente = c.id_cliente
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
                String estado = rs.getString("estado");
                String fecha = rs.getString("fecha_pedido");

                System.out.println("ID Pedido: " + idPedido +
                        " | Cliente: " + nombre + " " + apellidos +
                        " | Estado: " + estado +
                        " | Fecha: " + fecha);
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
    public String obtenerEstadoPedido(int idPedido) {
        String sql = "SELECT estado FROM pedidos WHERE id_pedido = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idPedido);

            ResultSet rs = ps.executeQuery();
            String estado = null;

            if (rs.next()) {
                estado = rs.getString("estado");
            }

            rs.close();
            ps.close();
            conn.close();

            return estado;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}