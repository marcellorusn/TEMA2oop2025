package ro.emanuel.scoala.dao;

import java.sql.*;
import java.util.ArrayList;
import ro.emanuel.scoala.helpers.DBHelper;
import ro.emanuel.scoala.pojo.Elev;

public class ElevDAO {

    // CREATE
    public static void createElev(Elev e) throws SQLException {
        Connection con = DBHelper.getConnection();
        String query = "insert into scoaladb (elev, hobby, nota) values (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, e.getElev());
        ps.setString(2, e.getHobby());
        ps.setInt(3, e.getNota());
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    // READ ALL
    public static ArrayList<Elev> getAll() throws SQLException {
        Connection con = DBHelper.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("select * from scoaladb");

        ArrayList<Elev> lista = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("id");
            String elev = rs.getString("elev");
            String hobby = rs.getString("hobby");
            int nota = rs.getInt("nota");
            lista.add(new Elev(id, elev, hobby, nota));
        }

        rs.close();
        st.close();
        con.close();

        return lista;
    }

    // UPDATE
    public static void updateElev(Elev e) throws SQLException {
        Connection con = DBHelper.getConnection();
        String query = "update scoaladb set elev = ?, hobby = ?, nota = ? where id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, e.getElev());
        ps.setString(2, e.getHobby());
        ps.setInt(3, e.getNota());
        ps.setInt(4, e.getId());
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    // DELETE
    public static boolean deleteElev(int id) throws SQLException {
        Connection con = DBHelper.getConnection();
        String query = "delete from scoaladb where id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        ps.close();
        con.close();
        return rows > 0;
    }
}
