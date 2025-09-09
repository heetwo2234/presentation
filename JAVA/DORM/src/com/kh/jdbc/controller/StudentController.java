package com.kh.jdbc.controller;

import java.util.List;

import com.kh.jdbc.model.vo.DormStudent;
import com.kh.jdbc.service.StudentService;
import com.kh.jdbc.view.StudentMenu;

public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        super();
        this.studentService = studentService;
    }

    public void insertStudent(String userId, int age, String dormitory,
                              String address, String gender) {
        DormStudent s = new DormStudent(0, userId, age, dormitory, address, gender, null);
        int result = studentService.insertStudent(s);

        if (result > 0) {
            new StudentMenu().displaySuccess("학생 등록");
        } else {
            new StudentMenu().displayFail("학생 등록");
        }
    }

    public void selectAllStudents() {
        List<DormStudent> list = studentService.selectAllStudents();
        new StudentMenu().printAllStudentList(list);
    }

    public void updateStudent(int studentNo, int age, String address, String gender) {
        DormStudent s = new DormStudent(studentNo, null, age, null, address, gender, null);
        int result = studentService.updateStudent(s);

        if (result > 0) {
            new StudentMenu().displaySuccess("학생 정보 변경");
        } else {
            new StudentMenu().displayFail("학생 정보 변경");
        }
    }

    public void deleteStudent(int studentNo) {
        int result = studentService.deleteStudent(studentNo);

        if (result > 0) {
            new StudentMenu().displaySuccess("학생 삭제");
        } else {
            new StudentMenu().displayFail("학생 삭제");
        }
    }

    public void searchStudentByName(String keyword) {
        List<DormStudent> list = studentService.searchStudentByName(keyword);
        new StudentMenu().printAllStudentList(list);
    }
}
