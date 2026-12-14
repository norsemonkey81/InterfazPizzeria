package Model;

import Entity.PizzeriaEntity;

import java.sql.*;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class PizzeriaDAO {

    private final ConexionBD conexionBD = new ConexionBD();


    public PizzeriaEntity comprobarCredenciales(PizzeriaEntity credenciales) throws SQLException {

        String sql = "select * from tusuarios where usuario=? and contrasenna=?;";

        Connection con = conexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, credenciales.getUsuario());
        ps.setString(2, credenciales.getContra());

        ResultSet rs = ps.executeQuery();
        if (!rs.next()) {
            return null; // No se encontró una coincidencia
        }
        PizzeriaEntity pzz = new PizzeriaEntity();
        pzz.setNomApe(rs.getString("nombre"));
        pzz.setUsuario(rs.getString("usuario"));
        pzz.setCorreo(rs.getString("correo"));
        pzz.setContra(rs.getString("contrasenna"));
        pzz.setTipo(rs.getString("tipo"));

        return pzz;
    }

    public List<PizzeriaEntity> listarPizzas() throws SQLException {
        String sql = "SELECT nombre, precio, descripcion,activa FROM tpizzas";
        List<PizzeriaEntity> pizzas = new ArrayList<>();

        try (Connection con = conexionBD.abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PizzeriaEntity pizza = new PizzeriaEntity();
                pizza.setNomPiz(rs.getString("nombre"));
                pizza.setPrecioPiz(rs.getDouble("precio"));
                pizza.setDescripcionPiz(rs.getString("Descripcion"));
                pizza.setActivaPiz(rs.getBoolean("Activa"));
                pizzas.add(pizza);
            }
        }

        return pizzas;
    }


    public int obtenerNumPizzas() throws SQLException {

        String sql = "Select count(*) from tpizzas";
        try (Connection con = conexionBD.abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }

    public int obtenerNumClientes() throws SQLException {
        String sql = "Select count(*) from tusuarios where tipo like'Usuario'";
        try (Connection con = conexionBD.abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }
    public List<PizzeriaEntity> listarPizzasCarta() throws SQLException {
        String sql = "SELECT id, nombre, precio, descripcion, activa, imagen FROM tpizzas";
        List<PizzeriaEntity> pizzas = new ArrayList<>();

        try (Connection con = conexionBD.abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PizzeriaEntity pizza = new PizzeriaEntity();

                pizza.setNomPiz(rs.getString("nombre"));
                pizza.setPrecioPiz(rs.getDouble("precio"));
                pizza.setDescripcionPiz(rs.getString("descripcion"));
                pizza.setImagenPizz(rs.getString("imagen"));
                pizza.setActivaPiz(rs.getBoolean("activa"));
                pizzas.add(pizza);
            }
        }

        return pizzas;
    }
    }

