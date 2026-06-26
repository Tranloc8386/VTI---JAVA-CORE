import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap ten cua ban: ");
        String name = scanner.nextLine();
        System.out.println("ten cua toi la:" + name);

        System.out.print("Nhap tuoi cua ban: ");
        int age = scanner.nextInt();
        System.out.println("tuoi cua toi la:" + age);

        System.out.print("Nhap msv: ");
        String msv = scanner.next();
        System.out.println("Msv cua toi la:" + msv);

          System.out.println("Nhap diem cua ban: ");
        if (scanner.hasNextInt()) {
            System.out.println("Yes");
        } else {
            System.out.println("NO");
        }

        System.out.print("Nhap a:");
        float a = scanner.nextFloat();

        System.out.print("Nhap b:");
        float b = scanner.nextFloat();
        System.out.print("Tong a va b la: " + (a + b));

        // viết chương trình tính tổng 2 số nhập vào(a,b);

//        boolean isContinue = true;
//
//        while (isContinue) {
//
//            System.out.print("nhập số thứ nhất: ");
//
//            int a = scanner.nextInt();
//
//            System.out.println();
//
//            System.out.print("nhập số thứ hai: ");
//
//            int b = scanner.nextInt();
//
//            int tong = a + b;
//
//            System.out.println("tổng của " + a + " và " + b + " là: " + tong);
//
//
//            System.out.println("Bạn có muốn thực hiện hiện tiếp không? nhập yes||no");
//
//            String result = scanner.next();
//
//            if (result.equals("yes")) {
//
//                isContinue = true;
//
//            } else if (result.equals("no")) {
//
//                isContinue = false;
//
//            }
//
//        }

    }
}
