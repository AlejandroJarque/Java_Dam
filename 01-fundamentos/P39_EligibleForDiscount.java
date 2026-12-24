
import java.util.Locale;
import java.util.Scanner;

/**
 * <div class="block">
 * <strong>Operators and Constants</strong><br/>
 * Program to calculate data<br/>
 * <img src="../../../../javadoc/resources/P39_EligibleForDiscount.png"/>
 * </div>
 */
public class P39_EligibleForDiscount {

    public final static double MIN_PURCHASE = 200.00;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // dot as decimal separator
        
        boolean card = scanner.nextBoolean();
        double spend = scanner.nextDouble();
        
        if((spend > 200.00) || (card == true)) {
            System.out.println("true");
        }else {
            System.out.println("false");
        }
        
       

        scanner.close();
    }
}
