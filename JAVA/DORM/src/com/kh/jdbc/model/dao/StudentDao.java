package com.kh.jdbc.model.dao;

import static com.kh.jdbc.common.JDBCTemplate.close;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.*;

import com.kh.jdbc.model.vo.DormStudent;

public class StudentDao {

    private Properties prop = new Properties();
    private static final String[] DORMITORIES = {"그리핀도르", "후플푸프", "래번클로", "슬리데린"};

    public StudentDao() {
        try {
            prop.loadFromXML(new FileInputStream("resources/student-query.xml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private String getRandomDormitory() {
        Random rand = new Random();
        return DORMITORIES[rand.nextInt(DORMITORIES.length)];
    }

    public int insertStudent(DormStudent s, Connection conn) {
        int result = 0;
        PreparedStatement pstmt = null;
        String sql = prop.getProperty("insertStudent");

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, s.getUser_Id());
            pstmt.setInt(2, s.getAge());
            pstmt.setString(3, getRandomDormitory());
            pstmt.setString(4, s.getAddress());
            pstmt.setString(5, s.getGender());

            result = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(pstmt);
        }
        
        return result;
    }

    public List<DormStudent> selectAllStudents(Connection conn) {
        List<DormStudent> list = new ArrayList<>();
        PreparedStatement pstmt = null;
        ResultSet rset = null;
        String sql = prop.getProperty("selectAllStudents");

        try {
            pstmt = conn.prepareStatement(sql);
            rset = pstmt.executeQuery();

            while(rset.next()) {
                DormStudent s = new DormStudent();
                s.setStudent_No(rset.getInt("STUDENT_NO"));
                s.setUser_Id(rset.getString("USER_ID"));
                s.setAge(rset.getInt("AGE"));
                s.setDormitory(rset.getString("DORMITORY"));
                s.setAddress(rset.getString("ADDRESS"));
                s.setGender(rset.getString("GENDER"));
                Timestamp ts = rset.getTimestamp("ENROLL_DATE");
                if(ts != null) s.setEnrollDate(ts.toLocalDateTime());
                list.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(rset);
            close(pstmt);
        }
        return list;
    }

    public int updateStudent(DormStudent s, Connection conn) {
        int result = 0;
        PreparedStatement pstmt = null;
        String sql = prop.getProperty("updateStudent");

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, s.getAge());
            pstmt.setString(2, s.getAddress());
            pstmt.setString(3, s.getGender());
            pstmt.setInt(4, s.getStudent_No());

            result = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(pstmt);
        }
        return result;
    }

    public int deleteStudent(int studentNo, Connection conn) {
        int result = 0;
        PreparedStatement pstmt = null;
        String sql = prop.getProperty("deleteStudent");

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentNo);

            result = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(pstmt);
        }
        return result;
    }

    public List<DormStudent> searchStudentByUserid(String keyword, Connection conn) {
        List<DormStudent> list = new ArrayList<>();
        PreparedStatement pstmt = null;
        ResultSet rset = null;
        String sql = prop.getProperty("searchStudentByName");

        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + keyword + "%");
            rset = pstmt.executeQuery();

            while(rset.next()) {
                DormStudent s = new DormStudent();
                s.setStudent_No(rset.getInt("STUDENT_NO"));
                s.setUser_Id(rset.getString("USER_ID"));
                s.setAge(rset.getInt("AGE"));
                s.setDormitory(rset.getString("DORMITORY"));
                s.setAddress(rset.getString("ADDRESS"));
                s.setGender(rset.getString("GENDER"));
                Timestamp ts = rset.getTimestamp("ENROLL_DATE");
                if(ts != null) s.setEnrollDate(ts.toLocalDateTime());
                list.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(rset);
            close(pstmt);
        }
        return list;
    }
}
