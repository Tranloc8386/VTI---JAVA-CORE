import java.time.LocalDate;
import java.util.Locale;
import java.util.Random;

public class RamdomDemo {

    public static void main(String[] args) {
        Random random = new Random();
        int x = random.nextInt();
        System.out.println("So nguyen kieu int: " + x);

        int y = random.nextInt(10);// in ra 0-9
        System.out.println("So nguyen kieu int: " + y);

//        int z = random.nextInt(10, 15);
//        System.out.println("So nguyen kieu int: " + z);
        //cach khac lay tu 10-15
        int z =  10 + random.nextInt(6) ;
        System.out.println("So nguyen kieu int tu 10-15: " + z);

        int minDay = (int) LocalDate.of(1990,1,1).toEpochDay();
        int maxDay = (int) LocalDate.of(2020,1,1).toEpochDay();

        long ramdomInt = minDay +  random.nextInt(maxDay-minDay);
        LocalDate ramdomDay = LocalDate.ofEpochDay(ramdomInt);
        System.out.println("So  ngay la: "+ ramdomDay);




    }
}
