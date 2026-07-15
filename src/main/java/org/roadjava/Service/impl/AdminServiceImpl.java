package org.roadjava.Service.impl;

import org.roadjava.Service.AdminService;
import org.roadjava.entity.AdminDO;
import org.roadjava.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminServiceImpl implements AdminService {
    @Override
    public boolean validateAdmin(AdminDO adminDO) {
        String userName = adminDO.getUsername();
        String pwd = adminDO.getPwd();
        String sql = "select pwd from manager where user_name = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet resultSet = null;
        try{
            conn = DBUtil.getConn();
            if (conn==null){
                return false;
            }
            ps = conn.prepareStatement(sql);
            ps.setString(1,adminDO.getUsername());
            resultSet = ps.executeQuery();
            while(resultSet.next()){
                String pwd1 = resultSet.getString(1);
                if(adminDO.getPwd().equals(pwd1)){
                    return true;
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            DBUtil.close(resultSet);
            DBUtil.closeConn(conn);
            DBUtil.closePs(ps);
        }
        return false;
    }
}
