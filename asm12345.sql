CREATE DATABASE Assignment;
USE Assignment;

CREATE TABLE USERS (
    username VARCHAR(50) PRIMARY KEY,
    matkhau VARCHAR(50),
    vaitro VARCHAR(50)
);

CREATE TABLE STUDENTS (
    MASV VARCHAR(50) PRIMARY KEY,
    HoTen VARCHAR(50),
    Email VARCHAR(50),
    SoDT VARCHAR(15),
    GioiTinh TINYINT(1),
    DiaChi VARCHAR(100),
    Hinh VARCHAR(255)
);

CREATE TABLE GRADE (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    MASV VARCHAR(50),
    Tienganh FLOAT,
    Tinhoc FLOAT,
    GDTC FLOAT,
    FOREIGN KEY (MASV) REFERENCES STUDENTS(MASV)
);

INSERT INTO USERS(username, matkhau, vaitro)
VALUES  
    ('admin1', '111', 'admin'),
    ('admin2', '222', 'admin'),
    ('admin3', '333', 'admin'),
    ('admin4', '444', 'admin'),
    ('admin5', '555', 'admin'),
    ('gv1', '666', 'giaovien'),
    ('gv2', '777', 'giaovien'),
    ('gv3', '888', 'giaovien'),
    ('gv4', '999', 'giaovien'),
    ('gv5', '000', 'giaovien');

INSERT INTO STUDENTS(MASV, HoTen, Email, SoDT, GioiTinh, DiaChi, Hinh)
VALUES
    ('SV001', 'Vũ Nam Bảo', 'baovn21@gmail.com', '982547232', 1, '123 Từ Liêm', 'F:/NetBeansProjects/Assignment_java3/src/Hinh/anhnen.PNG'),
    ('SV002', 'Nguyễn Vân Anh', 'anhhht11@gmail.com', '988364234', 0, '224 Láng', 'F:/NetBeansProjects/Assignment_java3/src/Hinh/anhnen.PNG'),
    ('SV003', 'Lê Thùy Linh', 'linhlt1992@gmail.com', '987352657', 0, '365 Lê Gia Tự', 'F:/NetBeansProjects/Assignment_java3/src/Hinh/anhnen.PNG'),
    ('SV004', 'Hoàng Hải Yến', 'yenhh3912@gmail.com', '982458233', 0, '64 Mỹ Đình', 'F:/NetBeansProjects/Assignment_java3/src/Hinh/anhnen.PNG'),
    ('SV005', 'Nguyên Hoàng Minh', 'minhnh201@gmail.com', '982637452', 1, '34 Lĩnh Nam , Hoàng Mai', 'F:/NetBeansProjects/Assignment_java3/src/Hinh/anhnen.PNG');

INSERT INTO GRADE(MASV, Tienganh, Tinhoc, GDTC)
VALUES  
    ('SV001', 9.3, 7.3, 9),
    ('SV004', 6.7, 7.8, 7),
    ('SV002', 7.1, 8.5, 6),
    ('SV003', 8.6, 7.5, 6),
    ('SV005', 6.2, 9.3, 8);

-- TRUY VẤN MẪU

SELECT * FROM USERS;
SELECT * FROM STUDENTS;
SELECT * FROM GRADE;

SELECT STUDENTS.MASV, STUDENTS.HoTen, Tienganh, Tinhoc, GDTC
FROM GRADE 
JOIN STUDENTS ON GRADE.MASV = STUDENTS.MASV
WHERE STUDENTS.MASV = 'SV001';

SELECT STUDENTS.HoTen, STUDENTS.MASV, Tienganh, Tinhoc, GDTC
FROM GRADE 
JOIN STUDENTS ON STUDENTS.MASV = GRADE.MASV 
ORDER BY (Tienganh + Tinhoc + GDTC) DESC;
