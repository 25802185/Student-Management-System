package org.roadjava.Service.impl;

import org.roadjava.Service.StudentService;
import org.roadjava.entity.StudentDO;
import org.roadjava.req.StudentRequest;
import org.roadjava.res.TableDTO;
import org.roadjava.util.DBUtil;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

public class StudentServiceImpl implements StudentService{

    //查询学生信息
    @Override
    public TableDTO retrieveStudents(StudentRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("select * from student_scores ");
        if(request.getSearchKey() != null && !"".equals(request.getSearchKey().trim())){
            sql.append("where student_id like '%" + request.getSearchKey().trim()+"%'");
        }
        sql.append("order by id asc limit ").append(request.getStart()).append(",").append(request.getPageSize());
        Connection conn= null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        TableDTO returnDTO = new TableDTO();
        try{
            conn = DBUtil.getConn();
            ps = conn.prepareStatement(sql.toString());
            rs = ps.executeQuery();
            returnDTO.setData(fillData(rs));
            //查询总记录数
            sql.setLength(0);
            sql.append("select count(*) from student_scores ");
            if(request.getSearchKey() != null && !"".equals(request.getSearchKey().trim())){
                sql.append("where student_id like '%" + request.getSearchKey().trim()+"%'");
            }
            ps = conn.prepareStatement(sql.toString());
            rs = ps.executeQuery();
            while(rs.next()){
                int totalCount = rs.getInt(1);
                returnDTO.setTotalCount(totalCount);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally{
            DBUtil.close(rs);
            DBUtil.closePs(ps);
            DBUtil.closeConn(conn);
        }
        return returnDTO;
    }


    //==========================================================
    public TableDTO tableAscOrDesc(StudentRequest request, String sortData) {
        StringBuilder sql = new StringBuilder();
        sql.append("select * from student_scores ");
        if(request.getSearchKey() != null && !"".equals(request.getSearchKey().trim())){
            sql.append("where student_id like '%" + request.getSearchKey().trim()+"%' ");
        }
        // 添加按平均成绩排序的逻辑
        // 由于平均成绩是计算出来的，我们需要先计算再排序
        // 但是这里我们不能直接在SQL中使用avg_score，因为它不是表中的字段
        // 所以我们需要先查询所有数据，然后在内存中排序

        // 先查询所有数据
        Connection conn= null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        TableDTO returnDTO = new TableDTO();
        try{
            conn = DBUtil.getConn();
            ps = conn.prepareStatement(sql.toString());
            rs = ps.executeQuery();
            Vector<Vector<Object>> data = fillData(rs);

            // 在内存中按平均成绩排序
            // 平均成绩在data的第9个元素（索引为9）
            data.sort((row1, row2) -> {
                int avgScore1 = (int) row1.get(9);
                int avgScore2 = (int) row2.get(9);
                if ("asc".equals(sortData)) {
                    return Integer.compare(avgScore1, avgScore2);
                } else {
                    return Integer.compare(avgScore2, avgScore1);
                }
            });

            returnDTO.setData(data);

            // 查询总记录数
            sql.setLength(0);
            sql.append("select count(*) from student_scores ");
            if(request.getSearchKey() != null && !"".equals(request.getSearchKey().trim())){
                sql.append("where student_id like '%" + request.getSearchKey().trim()+"%' ");
            }
            ps = conn.prepareStatement(sql.toString());
            rs = ps.executeQuery();
            while(rs.next()){
                int totalCount = rs.getInt(1);
                returnDTO.setTotalCount(totalCount);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally{
            DBUtil.close(rs);
            DBUtil.closePs(ps);
            DBUtil.closeConn(conn);
        }
        return returnDTO;
    }
    //==========================================================
    //处理结果集
    private static Vector<Vector<Object>> fillData(ResultSet rs) throws SQLException {
        Vector<Vector<Object>> data = new Vector<>();
        //处理结果集
        while(rs.next()) {
            Vector<Object> oneRecord = new Vector<>();
            int id = rs.getInt("id");
            int stu_id = rs.getInt("student_id");
            String name = rs.getString("name");
            int chinese = rs.getInt("chinese");
            int math = rs.getInt("math");
            int english = rs.getInt("english");
            int physics = rs.getInt("physics");
            int chemistry = rs.getInt("chemistry");
            int biology = rs.getInt("biology");
            int avg_score = (chinese + math + english + physics + chemistry + biology) / 6;
            String rank;
            if (avg_score >= 90 && avg_score <= 100) {
                rank = "优秀";
            } else if (avg_score >= 75 && avg_score < 90) {
                rank = "良好";
            } else if (avg_score >= 60 && avg_score < 75) {
                rank = "一般";
            } else {
                rank = "不及格";
            }
            oneRecord.addElement(id);
            oneRecord.addElement(stu_id);
            oneRecord.addElement(name);
            oneRecord.addElement(chinese);
            oneRecord.addElement(math);
            oneRecord.addElement(english);
            oneRecord.addElement(physics);
            oneRecord.addElement(chemistry);
            oneRecord.addElement(biology);
            oneRecord.addElement(avg_score);
            oneRecord.addElement(rank);

            data.addElement(oneRecord);
        }
        return data;
    }
    //添加学生信息
    //根据id查询学生信息
    @Override
    public boolean add(StudentDO studentDO) {
        Connection conn = null;
        PreparedStatement checkPs = null;
        PreparedStatement insertPs = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConn();
            // 开启事务，防止检查和插入之间出现并发问题
            conn.setAutoCommit(false);

            // 1. 先检查student_id是否已存在
            String checkSql = "select count(1) from student_scores where student_id = ?";
            checkPs = conn.prepareStatement(checkSql);
            checkPs.setInt(1, studentDO.getStudent_id());
            rs = checkPs.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {
                // student_id已存在，回滚事务并返回false
                conn.rollback();
                return false;
            }

            // 2. 如果不存在，则执行插入操作
            StringBuilder sql = new StringBuilder();
            sql.append("insert into student_scores(student_id,name,chinese,math,english,physics,chemistry,biology) values(?,?,?,?,?,?,?,?)");

            insertPs = conn.prepareStatement(sql.toString());
            insertPs.setInt(1, studentDO.getStudent_id());
            insertPs.setString(2, studentDO.getName());
            insertPs.setInt(3, studentDO.getChinese());
            insertPs.setInt(4, studentDO.getMath());
            insertPs.setInt(5, studentDO.getEnglish());
            insertPs.setInt(6, studentDO.getPhysics());
            insertPs.setInt(7, studentDO.getChemistry());
            insertPs.setInt(8, studentDO.getBiology());

            int rows = insertPs.executeUpdate();
            // 提交事务
            conn.commit();
            return rows == 1;

        } catch (Exception e) {
            e.printStackTrace();
            // 发生异常时回滚事务
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            // 关闭资源
            DBUtil.close(rs);
            DBUtil.closePs(checkPs);
            DBUtil.closePs(insertPs);
            DBUtil.closeConn(conn);
        }
        return false;
    }

    public StudentDO getById(int selectedId) {
        StringBuilder sql = new StringBuilder("select * from student_scores where student_id = ?");
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        StudentDO studentDO = new StudentDO();
        try {
            conn = DBUtil.getConn();
            ps = conn.prepareStatement(sql.toString());
            ps.setInt(1,selectedId);
            rs = ps.executeQuery();
            while(rs.next()) {
                Vector<Object> oneRecord = new Vector<>();
                int student_id = rs.getInt("student_id");
                String name = rs.getString("name");
                int chinese = rs.getInt("chinese");
                int math = rs.getInt("math");
                int english = rs.getInt("english");
                int physics = rs.getInt("physics");
                int chemistry = rs.getInt("chemistry");
                int biology = rs.getInt("biology");
//                int avg_score = (chinese + math + english + physics + chemistry + biology) / 6;
//                String rank;
//                if (avg_score >= 90 && avg_score <= 100) {
//                    rank = "优秀";
//                } else if (avg_score >= 75 && avg_score < 90) {
//                    rank = "良好";
//                } else if (avg_score >= 60 && avg_score < 75) {
//                    rank = "一般";
//                } else {
//                    rank = "不及格";
//                }
                studentDO.setStudent_id(student_id);
                studentDO.setName(name);
                studentDO.setChinese(chinese);
                studentDO.setMath(math);
                studentDO.setEnglish(english);
                studentDO.setPhysics(physics);
                studentDO.setChemistry(chemistry);
                studentDO.setBiology(biology);
            }
            return studentDO;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs);
            DBUtil.closePs(ps);
            DBUtil.closeConn(conn);
        }
        return null;
    }
    //修改成绩
    @Override
    public boolean update(StudentDO studentDO) {
        StringBuilder sql = new StringBuilder();
        sql.append("update student_scores set chinese=?,math=?,english=?,physics=?,chemistry=?,biology=? where student_id=?");
        Connection conn= null;
        PreparedStatement ps = null;
        try{

            conn = DBUtil.getConn();
            ps = conn.prepareStatement(sql.toString());
//            ps.setString(2,studentDO.getName());
            ps.setInt(1,studentDO.getChinese());
            ps.setInt(2,studentDO.getMath());
            ps.setInt(3,studentDO.getEnglish());
            ps.setInt(4,studentDO.getPhysics());
            ps.setInt(5,studentDO.getChemistry());
            ps.setInt(6,studentDO.getBiology());
            ps.setInt(7,studentDO.getStudent_id());
            return ps.executeUpdate() == 1;

        }catch (Exception e){
            e.printStackTrace();
        }finally{
            DBUtil.closePs(ps);
            DBUtil.closeConn(conn);
        }
        return false;
    }

    @Override
    public boolean delete(int[] selectedStudentIds) {
        StringBuilder sql = new StringBuilder();
        sql.append("delete from student_scores where student_id in (");
        for(int i = 0;i<selectedStudentIds.length;i++){
            sql.append("?");
            if(i != selectedStudentIds.length - 1){
                sql.append(",");
            }
        }
        sql.append(")");
        Connection conn= null;
        PreparedStatement ps = null;
        try{
            conn = DBUtil.getConn();
            ps = conn.prepareStatement(sql.toString());
            for(int i = 0;i<selectedStudentIds.length;i++){
                ps.setInt(i+1,selectedStudentIds[i]);
            }
            return ps.executeUpdate() == selectedStudentIds.length;
        }catch (Exception e){
            e.printStackTrace();
        }finally{
            DBUtil.closePs(ps);
            DBUtil.closeConn(conn);
        }
        return false;
    }

    //统计信息--------------------------------------------------------------------
    // 更新所有学生的平均成绩
    public void updateAvgScores() {
        String sql = "UPDATE student_scores " +
                "SET avg_score = (chinese + math + english + physics + chemistry + biology) / 6.0";

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBUtil.getConn();
            ps = conn.prepareStatement(sql);
            ps.executeUpdate(); // 执行更新操作
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.closePs(ps);
            DBUtil.closeConn(conn);
        }
    }

    // 根据条件查询学生数量
    @Override
    public int getStuNum(String condition) {
        String sqlBase = "SELECT COUNT(*) AS count FROM student_scores WHERE 1=1 ";
        StringBuilder sql = new StringBuilder();
        sql.append(sqlBase);

        // 拼接查询条件
        if (condition != null && !condition.trim().isEmpty()) {
            sql.append("AND ").append(condition);
        }
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int count = 0;
        try {
            conn = DBUtil.getConn();
            ps = conn.prepareStatement(sql.toString());
            rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt("count");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs);
            DBUtil.closePs(ps);
            DBUtil.closeConn(conn);
        }

        return count;
    }
    //--------------------------------------------------------------------

    //查询总人数
    @Override
    public int getStuNumS() {
        StringBuilder sql = new StringBuilder();
        sql.append("select count(*) from student_scores");
        Connection conn= null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int count = 0;
        try{
            conn = DBUtil.getConn();
            ps = conn.prepareStatement(sql.toString());
            rs = ps.executeQuery();
            while(rs.next()){
                count = rs.getInt(1);
            }
            return count;
        }catch (Exception e){
            e.printStackTrace();
        }finally{
            DBUtil.close(rs);
            DBUtil.closePs(ps);
            DBUtil.closeConn(conn);
        }
        return count;
    }

}
