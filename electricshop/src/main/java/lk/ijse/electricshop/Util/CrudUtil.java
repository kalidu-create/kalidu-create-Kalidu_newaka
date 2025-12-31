/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Util;


import lk.ijse.electricshop.Db.Dbconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;

public class CrudUtil {

    public static <T> T execute(String sql, Object... obj) throws SQLException {
        Connection conn = Dbconnection.getInstance().getConnection();

        PreparedStatement ptsm = conn.prepareStatement(sql);

        for (int i = 0; i < obj.length; i++) {
            ptsm.setObject(i + 1, obj[i]);
        }

            if (sql.startsWith("select") || sql.startsWith("SELECT")) {
                ResultSet results = ptsm.executeQuery();
                return (T) results;
        } else {
                int result = ptsm.executeUpdate();
                boolean results = result > 0;
                return (T)(Boolean ) results;
            }
    }

}