package com.kh.jdbc.service;

import static com.kh.jdbc.common.JDBCTemplate.*;

import java.sql.Connection;
import java.util.List;

import com.kh.jdbc.model.dao.StudentDao;
import com.kh.jdbc.model.vo.DormStudent;

public class StudentService {
    
    private StudentDao dao = new StudentDao();
    
    public int insertStudent(DormStudent s) {
        Connection conn = getConnection();
        int result = dao.insertStudent(s, conn);
        if(result > 0) commit(conn);
        else rollback(conn);
        close(conn);
        return result;
    }
    
    public List<DormStudent> selectAllStudents() {
        Connection conn = getConnection();
        List<DormStudent> list = dao.selectAllStudents(conn);
        close(conn);
        return list;
    }
    
    public int updateStudent(DormStudent s) {
        Connection conn = getConnection();
        int result = dao.updateStudent(s, conn);
        if(result > 0) commit(conn);
        else rollback(conn);
        close(conn);
        return result;
    }
    
    public int deleteStudent(int student_No) {
        Connection conn = getConnection();
        int result = dao.deleteStudent(student_No, conn);
        if(result > 0) commit(conn);
        else rollback(conn);
        close(conn);
        return result;
    }
    
    public List<DormStudent> searchStudentByName(String keyword) {
        Connection conn = getConnection();
        List<DormStudent> list = dao.searchStudentByUserid(keyword, conn);
        close(conn);
        return list;
    }
}
