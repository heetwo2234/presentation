DROP TABLE STUDENT;
CREATE TABLE STUDENT (
    STUDENT_NO NUMBER PRIMARY KEY,      -- 학번
    USER_ID VARCHAR2(50) NOT NULL,      -- 이름
    AGE NUMBER,                         -- 나이
    DORMITORY VARCHAR2(20),             -- 기숙사
    ADDRESS VARCHAR2(200),              -- 주소
    GENDER CHAR(3),                -- 성별
    ENROLL_DATE DATE DEFAULT SYSDATE    -- 등록일
);

CREATE SEQUENCE SEQ_STUDENT_NO

