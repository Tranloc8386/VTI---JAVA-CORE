public class Main {
    // Question 1
    public static void printEvenNumbers() {
        for (int i = 2; i < 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // Question 2
    public static void printAccounts(Account[] accounts) {
        for (int i = 0; i < accounts.length; i++) {
            System.out.println("Thong tin account thu " + (i + 1) + " la:");
            System.out.println("Email: " + accounts[i].email);
            System.out.println("Full name: " + accounts[i].fullName);
            System.out.println("Phong ban: " + (accounts[i].department == null ? "Chua co" : accounts[i].department.departmentName));
            System.out.println();
        }
    }

    // Question 3
    public static void printPositiveNumbers() {
        for (int i = 1; i < 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        printEvenNumbers();
        printPositiveNumbers();

        Department dept1 = new Department();
        dept1.departmentId = 1;
        dept1.departmentName = "Sale";

        Account acc1 = new Account();
        acc1.email = "a@gmail.com";
        acc1.fullName = "Nguyen Van A";
        acc1.department = dept1;

        Account acc2 = new Account();
        acc2.email = "b@gmail.com";
        acc2.fullName = "Nguyen Thi B";
        acc2.department = null;

        Account[] accounts = {acc1, acc2};
        printAccounts(accounts);
    }
}