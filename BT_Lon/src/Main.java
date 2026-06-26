import src.Student;
import src.StudentManagement;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StudentManagement sm = new StudentManagement();
        sm.initData();
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            sm.showMenu();
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    sm.displayStudents();
                    break;

                case 2:
                    sm.addStudent();
                    break;
                case 3:
                    System.out.print("Nhap id can tim: ");
                    int id = scanner.nextInt();
                    Student s = sm.findStudentById(id);
                    System.out.println(s != null ? s : "Khong tim thay!");
                    break;
                case 4:
                    System.out.print("Nhap id can cap nhat: ");
                    int uid = scanner.nextInt();
                    sm.updateStudent(uid);
                    break;
            };

        }while (choice != 0);
    }
}