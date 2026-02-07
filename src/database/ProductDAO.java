package database;


import model.Clothing;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {



    public void addClothing(Clothing c) {
        String sql = "INSERT INTO clothing(name, price, size, brand) VALUES (?,?,?,?)";
        Connection con = DatabaseConnection.getConnection();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, c.getName());
            ps.setDouble(2, c.getPrice());
            ps.setString(3, c.getSize());
            ps.setString(4, c.getBrand());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(con);
        }
    }


    public List<Clothing> getAllClothing() {
        List<Clothing> list = new ArrayList<>();
        String sql = "SELECT * FROM clothing";
        Connection con = DatabaseConnection.getConnection();
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new Clothing(
                        rs.getInt("product_id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getString("size"),
                        rs.getString("brand")
                ));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(con);
        }
        return list;
    }


    public void deleteClothing(int id) {
        String sql = "DELETE FROM clothing WHERE product_id = ?";
        Connection con = DatabaseConnection.getConnection();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(con);
        }
    }
}