/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import utils.DButil;

/**
 *
 * @author Nguyễn Khoa Nguyên
 */
public class tblHomestaysDao {

    public List<tblHomestaysDto> searchByAddress(String addr) {
        List<tblHomestaysDto> listHomeStay = new ArrayList<>();
        tblUsersDao usersDao = new tblUsersDao();
        String sql = "Select * from tblHomestays where address like ?";

        try ( Connection conn = DButil.getConnection();  PreparedStatement ptm = conn.prepareStatement(sql)) {
            ptm.setString(1, "%" + addr + "%");
            try ( ResultSet rs = ptm.executeQuery()) {
                while (rs.next()) {
                    String homeID = rs.getString("homeID");
                    String description = rs.getString("description");
                    int price = rs.getInt("price");
                    String address = rs.getString("address");
                    tblUsersDto userID = usersDao.searchById(rs.getString("userID"));

                    listHomeStay.add(new tblHomestaysDto(homeID, description, price, address, userID));
                }
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(tblHomestaysDao.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(tblHomestaysDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return listHomeStay;
    }

    public boolean deleteHomestay(String homeID) {

        String sql = "DELETE FROM tblHomestays WHERE homeID = ?";

        try ( Connection conn = DButil.getConnection();  PreparedStatement ptm = conn.prepareStatement(sql)) {

            ptm.setString(1, homeID);

            int rows = ptm.executeUpdate();

            return rows > 0; // nếu xóa thành công

        } catch (Exception e) {
            throw new RuntimeException("Error deleting homestay", e);
        }
    }
}
