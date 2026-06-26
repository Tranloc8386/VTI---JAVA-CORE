public class Demofunction {

    int tinhtTong(int a, int b){
        return a+b;
    }
    void getName(String name){
        System.out.println("Ten cua ban: " + name);
    }
    public static void main(String[] args) {
        Demofunction demofunction = new Demofunction();
        demofunction.tinhtTong(3,6);
        System.out.println("Tong la: " + demofunction.tinhtTong(3,6));



    }
}
