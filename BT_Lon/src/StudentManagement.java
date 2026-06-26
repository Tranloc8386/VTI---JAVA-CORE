package src;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
    ArrayList<Student> studentsList = new ArrayList<Student>();
    Scanner scanner = new Scanner(System.in);

    public void initData() {
        Student sv1 = new Student(1, "Tran Huu Loc", 32, "tranloc@gmail.com");
        Student sv2 = new Student(2, "Tran B", 32, "B@gmail.com");
        Student sv3 = new Student(3, "Tran C", 32, "C@gmail.com");

        studentsList.add(sv1);
        studentsList.add(sv2);
        studentsList.add(sv3);

    }

    public void displayStudents() {
        for (Student i : studentsList) {
            System.out.println(i);
        }
    }

    public void addStudent() {
        System.out.print("Nhap id sinh vien: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // xóa dòng thừa
        System.out.print("Nhap ten sinh vien:");
        String name = scanner.nextLine();
        System.out.print("Nhap tuoi: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // xóa dòng thừa
        System.out.print("Nhap email:");
        String email = scanner.nextLine();

        Student s = new Student(id, name, age, email);
        studentsList.add(s);

    }

    public void showMenu() {

        System.out.println("--------Menu--------");
        System.out.println("1. Hiển thị danh sách sinh viên");
        System.out.println("2. Thêm sinh viên");
        System.out.println("3. Tìm sinh viên theo ID");
        System.out.println("4. Cập nhật sinh viên");
        System.out.println("0. Thoát");
        System.out.print("Chọn chức năng: ");

    }

    public Student findStudentById(int id) {
        for (Student s : studentsList) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public void updateStudent(int id) {
        Student s = findStudentById(id);
        if (s == null) {
            System.out.println("Khong tim thay sinh vien: " + id);
            return;
        }
        scanner.nextLine();
        System.out.print("Nhap ten moi: ");
        String name = scanner.nextLine();
        System.out.print("Nhap tuoi moi: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nhap email moi: ");
        String email = scanner.nextLine();

        s.setName(name);
        s.setAge(age);
        s.setEmail(email);
        System.out.println("Cap nhat thanh cong");
    }


}
