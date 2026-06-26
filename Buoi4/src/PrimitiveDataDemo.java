public class PrimitiveDataDemo {
    public static void main(String[] args) {

//        //int
//        int[] points = new int[5];
//        for (int e : points) {
//            System.out.println(e);
//        }
//
//        String[] nameArray = new String[5];
//        for(String i : nameArray){
//            System.out.println(i);
//        }

        Student[] students = new Student[5];
        students[0] = new Student();
        students[1] = new Student();
        students[3] = new Student();
        students[4] = new Student();

        students[0].id = 23;
        students[0].name = "Minh";
        students[1].id = 12;
        students[1].name = "Hoang";
        students[3].id = 7;
        students[3].name = "Tan";
        students[4].id = 34;
        students[4].name = "Tuan";


        for (Student student : students) {
            if (student == null) {
                System.out.println("null");
            } else {
                System.out.println(student.id + " " + student.name);
            }
        }
    }
}
