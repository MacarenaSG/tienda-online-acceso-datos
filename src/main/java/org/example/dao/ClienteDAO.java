package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void insertarCliente(Cliente cliente) {
        String sql = "INSERT INTO clientes(nombre, apellidos, email, telefono, ciudad) VALUES (?,?,?,?,?)";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getEmail());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getCiudad());

            ps.executeUpdate();
            ps.close();
            conn.close();

            System.out.println("Cliente insertado con exito");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Cliente> consultarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try {
            Connection conn = DatabaseConnection.conectar();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getString("ciudad")
                );
                clientes.add(cliente);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return clientes;
    }

    public boolean existeCliente(int idCliente) {
        String sql = "SELECT 1 FROM clientes WHERE id_cliente = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idCliente);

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

    public boolean actualizarCiudad(int idCliente, String ciudad) {
        String sql = "UPDATE clientes SET ciudad = ? WHERE id_cliente = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, ciudad);
            ps.setInt(2, idCliente);

            int filasAfectadas = ps.executeUpdate();

            ps.close();
            conn.close();

            if (filasAfectadas > 0) {
                System.out.println("Ciudad actualizada con exito");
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

    public boolean actualizarTelefono(int idCliente, String telefono) {
        String sql = "UPDATE clientes SET telefono = ? WHERE id_cliente = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, telefono);
            ps.setInt(2, idCliente);

            int filasAfectadas = ps.executeUpdate();

            ps.close();
            conn.close();

            if (filasAfectadas > 0) {
                System.out.println("Telefono actualizado con exito");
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

    public boolean eliminarCliente(int idCliente) {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";

        try {
            Connection conn = DatabaseConnection.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idCliente);

            int filasAfectadas = ps.executeUpdate();

            ps.close();
            conn.close();

            if (filasAfectadas > 0) {
                System.out.println("Cliente eliminado con exito");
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
}