package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.DetallePedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetallePedidoDAO {

    public boolean insertarDetallePedido(DetallePedido detallePedido) {
        String sql = "INSERT INTO detalle_pedido(id_pedido, id_producto, cantidad) VALUES (?,?,?)";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, detallePedido.getIdPedido());
            ps.setInt(2, detallePedido.getIdProducto());
            ps.setInt(3, detallePedido.getCantidad());

            int filasAfectadas = ps.executeUpdate();

            ps.close();
            conn.close();

            if (filasAfectadas > 0) {
                System.out.println("Detalle de pedido insertado con exito");
                return true;
            } else {
                System.out.println("No se pudo insertar el detalle del pedido");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Error: el ID del pedido o del producto no existe, o los datos no son validos.");
            return false;
        }
    }

    public List<DetallePedido> consultarDetallesPorPedido(int idPedido) {
        List<DetallePedido> detalles = new ArrayList<>();
        String sql = "SELECT * FROM detalle_pedido WHERE id_pedido = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idPedido);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                DetallePedido detalle = new DetallePedido(
                        rs.getInt("id_detalle"),
                        rs.getInt("id_pedido"),
                        rs.getInt("id_producto"),
                        rs.getInt("cantidad")
                );
                detalles.add(detalle);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return detalles;
    }
}