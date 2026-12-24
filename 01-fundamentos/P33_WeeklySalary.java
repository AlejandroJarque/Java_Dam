import java.util.Locale;
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P33_WeeklySalary.png"/>
 * </div>
 */
public class P33_WeeklySalary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // dot as decimal separator
        
        int hours = scanner.nextInt();
        double rate = scanner.nextDouble();
        double salary = hours * rate;
        
        System.out.printf(Locale.US, "Weekly salary: %.2f\n",salary);
        
        
        scanner.close();
    }
}
