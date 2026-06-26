public class StudentManagament {
    public static void main(String[] args) {
        Student sv1 = new Student();
        sv1.id = 1;
        sv1.name = "Nguyen van A";
        sv1.soChan = 2;
        sv1.soTay = 2;

        System.out.println(sv1.toString());

        Student sv2 = new Student(4, "tran thi B");
        System.out.println(sv2);

        Student sv3 = new Student(3, "nguyen thi C", 4,3);
        System.out.println(sv3);

        Student sv4 = new Student();
        sv4.setId(9);
        sv4.setName("nguyen van D");
        System.out.println(sv4.getId() + " " + sv4.getName());


    }
}
