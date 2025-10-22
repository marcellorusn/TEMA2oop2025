package ro.emanuel.cantari.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import ro.emanuel.cantari.helpers.DBHelper;
import ro.emanuel.cantari.pojo.Cantare;

public class CantareDAO {
	
		//Read
			public static ArrayList<Cantare> getAll() throws SQLException {

				// Open
				Connection conn = DBHelper.getConnection();

				// Create
				Statement stmt = conn.createStatement();

				ArrayList<Cantare> result = new ArrayList<Cantare>();

				// Execute
				String query = "select * from cantari";
				ResultSet rs = stmt.executeQuery(query);

				// Process
				while (rs.next()) {

					int id = rs.getInt("id");
					String compositor = rs.getString("compozitor");
					String tara = rs.getString("tara");
					int ascultari = rs.getInt("ascultari");
					Cantare c = new Cantare(id, compositor, tara, ascultari);
					result.add(c);
				}

				return result;

			}

			public static void createCantari(Cantare cantare) throws SQLException {
				Connection con = DBHelper.getConnection();

				String query = "insert into cantari(compozitor, tara, ascultari)values(?,?,?)";
				PreparedStatement s = con.prepareStatement(query);
				
				s.setString(1, cantare.getCompozitor());
			
				s.setString(2, cantare.getTara());
				
				s.setInt(3, cantare.getAscultari());

				s.executeUpdate();

				DBHelper.closeConnection();

			}

			public static boolean deleteCantari(int id) throws SQLException {
				Connection con = DBHelper.getConnection();
				String query = "delete from cantari where id = " + id;
				Statement s = con.createStatement();

				int affectedRows = s.executeUpdate(query);

				DBHelper.closeConnection();

				return affectedRows > 0;

			}

			public static void update(Cantare c) throws Exception {
				Connection con = DBHelper.getConnection();
				String query = "update cantari set compozitor = ?, tara = ?, ascultari = ? where id =?";
				PreparedStatement p = con.prepareStatement(query);
				
				p.setString(1, c.getCompozitor());
				p.setString(2, c.getTara());
				p.setInt(3, c.getAscultari());
				p.setInt(4, c.getId());
				
				p.execute();
				
				DBHelper.closeConnection();
			}

		}



