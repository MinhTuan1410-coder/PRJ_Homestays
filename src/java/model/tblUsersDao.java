/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import utils.DButil;

/**
 *
 * @author Nguyễn Khoa Nguyên
 */
public class tblUsersDao {

    public tblUsersDto checkLogin(String user, String pass) {
        String sql = "Select * from tblUsers where userID = ? and password = ?";
        tblUsersDto tblUser = null;
        try ( Connection conn = DButil.getConnection();  PreparedStatement ptm = conn.prepareStatement(sql)) {

            ptm.setString(1, user);
            ptm.setString(2, pass);

            try ( ResultSet rs = ptm.executeQuery()) {
                if (rs.next()) {
                    String userID = rs.getString("userID");
                    String fullname = rs.getString("fullname");
                    String roleID = rs.getString("roleID");
                    String password = rs.getString("password");

                    tblUser = new tblUsersDto(userID, fullname, roleID, password);

                }

            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(tblUsersDao.class
                    .getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {
            Logger.getLogger(tblUsersDao.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
        return tblUser;
    }
    
    public tblUsersDto searchById(String userId){
        String sql = "Select * from tblUsers where userID = ?";
        tblUsersDto tblUser = null;
        try ( Connection conn = DButil.getConnection();  PreparedStatement ptm = conn.prepareStatement(sql)) {

            ptm.setString(1, userId);

            try ( ResultSet rs = ptm.executeQuery()) {
                if (rs.next()) {
                    String userID = rs.getString("userID");
                    String fullname = rs.getString("fullname");
                    String roleID = rs.getString("roleID");
                    String password = rs.getString("password");

                    tblUser = new tblUsersDto(userID, fullname, roleID, password);

                }

            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(tblUsersDao.class
                    .getName()).log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {
            Logger.getLogger(tblUsersDao.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
        return tblUser;
    }
}
