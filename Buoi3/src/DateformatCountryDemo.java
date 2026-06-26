import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

public class DateformatCountryDemo {

    public static void main(String[] args) {
        //cach1
        Locale locale = new Locale("vi", "VN");
        DateFormat dateFormat = DateFormat.getDateInstance(DateFormat.FULL, locale);
        String date = dateFormat.format(new Date());
        System.out.println(date);

        //cach2
        Locale locale2 = Locale.of("en", "US");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy", locale);
        String date2 = LocalDate.now().format(dateTimeFormatter);
        System.out.println(date2);
    }
}
