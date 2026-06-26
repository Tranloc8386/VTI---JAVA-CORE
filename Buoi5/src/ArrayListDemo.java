import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        int[] array = {1, 2, 4};
        // Student [] arrayStudent = {sv1,sv2};
        ArrayList<Integer> pointList = new ArrayList<Integer>();
        //them phan tu
        pointList.add(1);
        pointList.add(2);
        pointList.add(3);
        //hien thi dannh sach cac phan tu
        for (Integer e : pointList) {
            System.out.println(e);
        }

        //xoa phan tu theo chi so Index
        //xoa phan tu thu 3
        pointList.remove(2);
        System.out.println(pointList);

        //xoa tat ca cac phan tu
        pointList.clear();
        System.out.println(pointList);


        // khoi tao mang danh sach ten su dung ArrayList
        ArrayList<String> nameListt = new ArrayList<String>();
        nameListt.add("tuan");
        nameListt.add("minh");
        System.out.println(nameListt);

        //khoi tao mang danh sach snh vien su dung ArrayList, in ra man hinh
        ArrayList<Student> studentsList = new ArrayList<Student>();
        studentsList.add(new Student(67, "loc", 2, 2));
        studentsList.add(new Student(88, "minh", 2, 2));
        System.out.println(studentsList);

        boolean isfount = false;
        for (Student s : studentsList) {
            if (s.getId() == 67) {
                System.out.println("tim thay sinh vien id =100");
                System.out.println(s.toString());
                isfount = true;
                break;
            } else {
                System.out.println("Khong tim thay");
            }
        }


    }
}
