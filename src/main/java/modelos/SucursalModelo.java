package modelos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;

import database.MysqlConexion;
import entidades.Sucursales;
import interfaces.SucursalInterface;

public class SucursalModelo  implements SucursalInterface{
	
	public int registrar(Sucursales sucursal) {

        int value = 0;
        Connection cn = null;
        PreparedStatement psm = null;

        try {
            cn = MysqlConexion.getConexion();

            String sql = "INSERT INTO sucursales (nombre, region, provincia, distrito, direccion, fechaRegistro, gerente, dni, estado) VALUES (?, ?, ?, ?, ?, CURDATE(), ?, ?, ?)";

            psm = cn.prepareStatement(sql);
            psm.setString(1, sucursal.getNombre());
            psm.setString(2, sucursal.getRegion());
            psm.setString(3, sucursal.getProvincia());
            psm.setString(4, sucursal.getDistrito());
            psm.setString(5, sucursal.getDireccion());
            psm.setString(6, sucursal.getGerente());
            psm.setString(7, sucursal.getDni());
            psm.setBoolean(8, sucursal.isEstado());
            value = psm.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (psm != null) psm.close();
                if (cn != null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return value;
    }

    public List<Sucursales> listar() {

        List<Sucursales> sucursalList = new ArrayList<Sucursales>();
        Connection cn = null;
        PreparedStatement psm = null;
        ResultSet rs = null;

        try {
            cn = MysqlConexion.getConexion();

            String sql = "SELECT * FROM sucursales";

            psm = cn.prepareStatement(sql);
            rs = psm.executeQuery();

            while (rs.next()) {

                Sucursales sucursal = new Sucursales();

                sucursal.setId(rs.getInt("id"));
                sucursal.setNombre(rs.getString("nombre"));
                sucursal.setRegion(rs.getString("region"));
                sucursal.setProvincia(rs.getString("provincia"));
                sucursal.setDistrito(rs.getString("distrito"));
                sucursal.setDireccion(rs.getString("direccion"));
                sucursal.setFechaRegistro(rs.getDate("fechaRegistro"));
                sucursal.setGerente(rs.getString("gerente"));
                sucursal.setDni(rs.getString("dni"));
                sucursal.setEstado(rs.getBoolean("estado"));

                sucursalList.add(sucursal);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (psm != null) psm.close();
                if (cn != null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return sucursalList;
    }

}
