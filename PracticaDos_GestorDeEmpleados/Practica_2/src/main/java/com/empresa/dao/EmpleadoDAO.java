/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.empresa.dao;

import com.empresa.conexion.ConexionBD;
import com.empresa.modelo.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
/**
 *
 * @author jacki
 */
public class EmpleadoDAO {

    public void agregarEmpleado(Empleado emp) {

        String sql = "INSERT INTO empleado(nombre, apellido_paterno, apellido_materno, departamento_id, salario, numero_cuenta) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getApellidoPaterno());
            ps.setString(3, emp.getApellidoMaterno());
            ps.setInt(4, emp.getDepartamentoId()); 
            ps.setDouble(5, emp.getSalario());
            ps.setString(6, emp.getNumeroCuenta());

            ps.executeUpdate();
            System.out.println("Empleado agregado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al agregar: " + e.getMessage());
        }
    }

    public void modificarEmpleado(String numeroCuentaBusqueda, Empleado empActualizado) {

        String sql = """
        UPDATE empleado 
        SET nombre = ?, 
            apellido_paterno = ?, 
            apellido_materno = ?, 
            departamento_id = ?, 
            salario = ?, 
            numero_cuenta = ?
        WHERE numero_cuenta = ?
        """;

        try (Connection conn = ConexionBD.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empActualizado.getNombre());
            ps.setString(2, empActualizado.getApellidoPaterno());
            ps.setString(3, empActualizado.getApellidoMaterno());
            ps.setInt(4, empActualizado.getDepartamentoId());
            ps.setDouble(5, empActualizado.getSalario());
            ps.setString(6, empActualizado.getNumeroCuenta());
            ps.setString(7, numeroCuentaBusqueda);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Empleado modificado correctamente.");
            } else {
                System.out.println("No existe un empleado con ese numero de cuenta.");
            }

        } catch (SQLException e) {
            System.out.println("Error al modificar: " + e.getMessage());
        }
    }

    public void eliminarEmpleado(String numeroCuenta) {

        String sql = "DELETE FROM empleado WHERE numero_cuenta=?";

        try (Connection conn = ConexionBD.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, numeroCuenta);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Empleado eliminado correctamente.");
            } else {
                System.out.println("No existe un empleado con ese numero de cuenta.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }

    public void listarEmpleados() {

        String sql = """
        SELECT e.id, e.nombre, e.apellido_paterno, e.apellido_materno,
               d.nombre AS departamento, e.salario, e.numero_cuenta
        FROM empleado e
        JOIN departamento d ON e.departamento_id = d.id
        """;

        try (Connection conn = ConexionBD.conectar(); PreparedStatement ps = conn.prepareStatement(sql); java.sql.ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- LISTA DE EMPLEADOS ---");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre") + " "
                        + rs.getString("apellido_paterno") + " "
                        + rs.getString("apellido_materno"));
                System.out.println("Departamento: " + rs.getString("departamento"));
                System.out.println("Salario: " + rs.getDouble("salario"));
                System.out.println("Cuenta: " + rs.getString("numero_cuenta"));
                System.out.println("-----------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
    }

    public boolean existeNumeroCuenta(String numeroCuenta) {

        String sql = "SELECT 1 FROM empleado WHERE numero_cuenta = ? LIMIT 1";

        try (Connection conn = ConexionBD.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, numeroCuenta);

            java.sql.ResultSet rs = ps.executeQuery();

            return rs.next(); // Si encuentra registro devuelve true

        } catch (SQLException e) {
            System.out.println("Error al verificar existencia: " + e.getMessage());
        }

        return false;
    }
}
