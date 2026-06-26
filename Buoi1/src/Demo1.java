import java.util.Scanner;

public class Demo1 {
    public static void main(String[] args) {
        int a;
        a=10;
        Integer a1= 10;
        System.out.println("a1: " +a1);

        Integer a_w = Integer.valueOf(a);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap ki tu: ");
        String name = scanner.nextLine();
        System.out.println("So ki tu la:" + name.length());



    }
}
