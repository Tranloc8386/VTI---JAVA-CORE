import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Department department = new Department();
        department.departmentId = 1;
        department.departmentName = "Sale";

        Position position = new Position();
        position.positionId = 1;
        position.positionName = EPosition.DEV;

        Account account = new Account();
        account.accountId = 1;
        account.fullName = "Nguyen Van A";
        account.department = department;
        account.position = position;

        System.out.println(account.fullName);
        System.out.println(account.department.departmentName);
        System.out.println(account.position.positionName);

        if (account.department == null) {
            System.out.println("Nhan vien chua co phong ban");
        } else {
            System.out.println("Phong ban cua nhan vien nay la: " + account.department.departmentName);
        }

//        question2
        Account account2 = new Account();
        account2.accountId = 2;
        account2.fullName = "Nguyen Thi B";
        account2.groups = new String[]{"Java Fresher", "C# Fresher", "Python"};

        if (account2.groups == null || account2.groups.length == 0) {
            System.out.println("Nhân viên này chưa có group");
        } else if (account2.groups.length <= 2) {
            System.out.println("Group của nhân viên này là " + Arrays.toString(account2.groups));
        } else if (account2.groups.length == 3) {
            System.out.println("Nhân viên này là người quan trọng, tham gia nhiều group");
        } else {
            System.out.println("Nhân viên này là người hóng chuyện, tham gia tất cả các group");
        }

        //question3
        System.out.println(account.department == null
                ? "Nhan vien chua co phong ban"
                : "Phong ban cua nhan vien nay la: " + account.department.departmentName);

        //question4
        System.out.println(account.position.positionName == EPosition.DEV ? "Nguoi nay khong phai la Deverloper" : "Day la Deverloper");

        // Question 5
        Group group1 = new Group();
        group1.groupId = 1;
        group1.groupName = "Java Fresher";

        GroupAccount ga1 = new GroupAccount();
        GroupAccount ga2 = new GroupAccount();
// Tạo mảng groupAccounts cho nhóm 1
        GroupAccount[] groupAccounts = {ga1, ga2};
        switch (groupAccounts.length) {
            case 1:
                System.out.println("Nhóm có một thành viên");
                break;
            case 2:
                System.out.println("Nhóm có hai thành viên");
                break;
            case 3:
                System.out.println("Nhóm có ba thành viên");
                break;
            default:
                System.out.println("Nhóm có nhiều thành viên");
        }

// Question 6 - switch case lại Question 2
        int groupCount = account2.groups == null ? 0 : account2.groups.length;
        switch (groupCount) {
            case 0:
                System.out.println("Nhân viên này chưa có group");
                break;
            case 1:
            case 2:
                System.out.println("Group của nhân viên này là " + Arrays.toString(account2.groups));
                break;
            case 3:
                System.out.println("Nhân viên này là người quan trọng, tham gia nhiều group");
                break;
            default:
                System.out.println("Nhân viên này là người hóng chuyện, tham gia tất cả các group");
        }

// Question 7 - switch case lại Question 4
        switch (account.position.positionName) {
            case DEV:
                System.out.println("Day la Deverloper");
                break;
            default:
                System.out.println("Nguoi nay khong phai la Deverloper");
        }

        // Question 8
        Department dept2 = new Department();
        dept2.departmentId = 2;
        dept2.departmentName = "IT";

        account2.department = dept2;

        Account[] accounts = {account, account2};

        System.out.println("=== Thong tin Account ===");
        for (Account acc : accounts) {
            System.out.println("Email: " + acc.email + " | FullName: " + acc.fullName
                    + " | Phong ban: " + (acc.department == null ? "Chua co" : acc.department.departmentName));
        }

// Question 9
        Department[] departments = {department, dept2};

        System.out.println("=== Thong tin Phong Ban ===");
        for (Department dept : departments) {
            System.out.println("ID: " + dept.departmentId + " | Name: " + dept.departmentName);

        }

        //question10
        for (int i = 0; i < accounts.length; i++) {
            System.out.println("=== Thong tin Account " + i);
            System.out.println("Email: " + accounts[i].email);
            System.out.println("Full name: " + accounts[i].fullName);
            System.out.println("Phong ban: " + (accounts[i].department == null ? "Chua co" : accounts[i].department.departmentName));
            System.out.println();


        }

        // Question 12
        System.out.println("=== 2 Department dau tien ===");
        for (int i = 0; i < 2; i++) {
            System.out.println("Thong tin department thu " + (i + 1) + " la:");
            System.out.println("ID: " + departments[i].departmentId);
            System.out.println("Name: " + departments[i].departmentName);
            System.out.println();
        }

// Question 13
        System.out.println("=== Tat ca account ngoai tru account thu 2 ===");
        for (int i = 0; i < accounts.length; i++) {
            if (i == 1) continue;
            System.out.println("Email: " + accounts[i].email);
            System.out.println("Full name: " + accounts[i].fullName);
            System.out.println();
        }

// Question 14
        System.out.println("=== Account co id < 4 ===");
        for (Account acc : accounts) {
            if (acc.accountId < 4) {
                System.out.println("Email: " + acc.email);
                System.out.println("Full name: " + acc.fullName);
                System.out.println();
            }
        }

// Question 15
        System.out.println("=== So chan <= 20 ===");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }


        //question16
// Question 12 - WHILE
        System.out.println("=== 2 Department dau tien ===");
        int i = 0;
        while (i < departments.length) {
            if (i == 2) break;
            System.out.println("Thong tin department thu " + (i + 1) + " la:");
            System.out.println("ID: " + departments[i].departmentId);
            System.out.println("Name: " + departments[i].departmentName);
            System.out.println();
            i++;
        }

// Question 13 - WHILE
        System.out.println("=== Tat ca account ngoai tru account thu 2 ===");
        i = 0;
        while (i < accounts.length) {
            if (i == 1) {
                i++;
                continue;
            }
            System.out.println("Email: " + accounts[i].email);
            System.out.println("Full name: " + accounts[i].fullName);
            System.out.println();
            i++;
        }

// Question 14 - WHILE
        System.out.println("=== Account co id < 4 ===");
        i = 0;
        while (i < accounts.length) {
            if (accounts[i].accountId >= 4) {
                i++;
                continue;
            }
            System.out.println("Email: " + accounts[i].email);
            System.out.println("Full name: " + accounts[i].fullName);
            System.out.println();
            i++;
        }

// Question 15 - WHILE
        System.out.println("=== So chan <= 20 ===");
        i = 2;
        while (i <= 20) {
            System.out.print(i + " ");
            i += 2;
        }
    }
}

