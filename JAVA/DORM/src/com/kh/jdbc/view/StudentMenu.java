package com.kh.jdbc.view;

import java.util.List;
import java.util.Scanner;

import com.kh.jdbc.model.vo.DormStudent;
import com.kh.jdbc.service.StudentService;

public class StudentMenu {

    private Scanner sc = new Scanner(System.in);
    private StudentService service = new StudentService();

    public void mainMenu() {
        while(true) {
            System.out.println("\n===== 기숙사 배정 프로그램 =====");
            System.out.println("1. 학생 등록");
            System.out.println("2. 학생 전체 조회");
            System.out.println("3. 학생 수정");
            System.out.println("4. 학생 삭제");
            System.out.println("5. 이름으로 검색");
            System.out.println("0. 프로그램 종료");
            System.out.print("메뉴 선택 >> ");
            int menu = sc.nextInt();
            sc.nextLine();

            switch(menu) {
                case 1: insertStudent(); break;
                case 2: selectAllStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: searchStudentByName(); break;
                case 0: System.out.println("프로그램을 종료합니다."); return;
                default: System.out.println("잘못된 입력입니다.");
            }
        }
    }

    private void insertStudent() {
        System.out.print("이름: ");
        String name = sc.nextLine();
        System.out.print("나이: ");
        int age = sc.nextInt(); sc.nextLine();
        System.out.print("주소: ");
        String addr = sc.nextLine();
        System.out.print("성별(M/F): ");
        String gender = sc.nextLine();

        DormStudent s = new DormStudent();
        s.setUser_Id(name);
        s.setAge(age);
        s.setAddress(addr);
        s.setGender(gender);

        int result = service.insertStudent(s);
        if(result > 0) System.out.println("학생 등록 성공!");
        else System.out.println("학생 등록 실패!");
    }

    private void selectAllStudents() {
        List<DormStudent> list = service.selectAllStudents();
        if(list.isEmpty()) System.out.println("학생이 없습니다.");
        else list.forEach(System.out::println);
    }

    private void updateStudent() {
        System.out.print("수정할 학번: ");
        int no = sc.nextInt(); sc.nextLine();
        System.out.print("새 나이: ");
        int age = sc.nextInt(); sc.nextLine();
        System.out.print("새 주소: ");
        String addr = sc.nextLine();
        System.out.print("새 성별: ");
        String gender = sc.nextLine();

        DormStudent s = new DormStudent();
        s.setStudent_No(no);
        s.setAge(age);
        s.setAddress(addr);
        s.setGender(gender);

        int result = service.updateStudent(s);
        if(result > 0) System.out.println("학생 수정 성공!");
        else System.out.println("학생 수정 실패!");
    }

    private void deleteStudent() {
        System.out.print("삭제할 학번: ");
        int no = sc.nextInt(); sc.nextLine();

        int result = service.deleteStudent(no);
        if(result > 0) System.out.println("학생 삭제 성공!");
        else System.out.println("학생 삭제 실패!");
    }

    private void searchStudentByName() {
        System.out.print("검색할 이름 키워드: ");
        String keyword = sc.nextLine();

        List<DormStudent> list = service.searchStudentByName(keyword);
        if(list.isEmpty()) System.out.println("검색 결과가 없습니다.");
        else list.forEach(System.out::println);
    }
    
	public void displaySuccess(String msg) {
		System.out.println(msg + "에 성공적으로 완료하였습니다.");
	}
	
	public void displayFail(String msg) {
		System.out.println(msg + "에 실패하였습니다.");
	}

	public void printAllStudentList(List<DormStudent> list) {
	    if (list.isEmpty()) {
	        System.out.println("학생이 없습니다.");
	    } else {
	        System.out.println("===== 전체 학생 목록 =====");
	        for (DormStudent student : list) {
	            System.out.println(student);
	        }
	    }
	}
}
