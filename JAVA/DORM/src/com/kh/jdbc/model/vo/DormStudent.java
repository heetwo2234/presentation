package com.kh.jdbc.model.vo;

import java.time.LocalDateTime;

public class DormStudent {
    private int student_No;         // 학번
    private String user_Id;         // 이름
    private int age;               // 나이
    private String dormitory;      // 기숙사
    private String address;        // 주소
    private String gender;         // 성별
    private LocalDateTime enrollDate; // 등록일

    public DormStudent() {}

    public DormStudent(int studentNo, String userId, int age, String dormitory,
                   String address, String gender, LocalDateTime enrollDate) {
        this.student_No = studentNo;
        this.user_Id = userId;
        this.age = age;
        this.dormitory = dormitory;
        this.address = address;
        this.gender = gender;
        this.enrollDate = enrollDate;
    }
    
    
    
    public int getStudent_No() {
		return student_No;
	}

	public void setStudent_No(int student_No) {
		this.student_No = student_No;
	}

	public String getUser_Id() {
		return user_Id;
	}

	public void setUser_Id(String user_Id) {
		this.user_Id = user_Id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getDormitory() {
		return dormitory;
	}

	public void setDormitory(String dormitory) {
		this.dormitory = dormitory;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDateTime getEnrollDate() {
		return enrollDate;
	}

	public void setEnrollDate(LocalDateTime enrollDate) {
		this.enrollDate = enrollDate;
	}

	@Override
    public String toString() {
        return "Student [학번=" + student_No + ", 이름=" + user_Id + ", 나이=" + age +
                ", 기숙사=" + dormitory + ", 주소=" + address +
                ", 성별=" + gender + ", 등록일=" + enrollDate + "]";
    }
}
