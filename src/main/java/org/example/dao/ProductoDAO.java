package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public void insertarProducto(Producto producto) {
        String sql = "INSERT INTO productos(nombre, precio, stock, categoria) VALUES (?,?,?,?)";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getStock());
            ps.setString(4, producto.getCategoria());

            ps.executeUpdate();

            ps.close();
            conn.close();

            System.out.println("Producto insertado con exito");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Producto> consultarProductos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM productos";

        try {
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Producto producto = new Producto(
                        rs.getInt("id_producto"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock"),
                        rs.getString("categoria")
                );
                productos.add(producto);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return productos;
    }

    public boolean existeProducto(int idProducto) {
        String sql = "SELECT 1 FROM productos WHERE id_producto = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idProducto);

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

    public boolean actualizarStock(int idProducto, int stock) {
        String sql = "UPDATE productos SET stock = ? WHERE id_producto = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, stock);
            ps.setInt(2, idProducto);

            int filasAfectadas = ps.executeUpdate();

            ps.close();
            conn.close();

            if (filasAfectadas > 0) {
                System.out.println("Stock actualizado con exito");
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

    public boolean eliminarProducto(int idProducto) {
        String sql = "DELETE FROM productos WHERE id_producto = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idProducto);

            int filasAfectadas = ps.executeUpdate();

            ps.close();
            conn.close();

            if (filasAfectadas > 0) {
                System.out.println("Producto eliminado con exito");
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


    public Producto obtenerProductoPorId(int idProducto) {
        String sql = "SELECT * FROM productos WHERE id_producto = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idProducto);

            ResultSet rs = ps.executeQuery();

            Producto producto = null;

            if (rs.next()) {
                producto = new Producto(
                        rs.getInt("id_producto"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock"),
                        rs.getString("categoria")
                );
            }

            rs.close();
            ps.close();
            conn.close();

            return producto;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}

