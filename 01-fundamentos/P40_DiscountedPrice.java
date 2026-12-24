
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators and Constants</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P40_DiscountedPrice.png"/>
 * </div>
 */
public class P40_DiscountedPrice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        boolean card = scanner.nextBoolean();
        boolean offer = scanner.nextBoolean();
        boolean aproved = scanner.nextBoolean();
        
        if(((card == true) || (offer == true)) && (aproved == true)) {
            System.out.println("true");
        }else {
            System.out.println("false");
        }

        
    }
}
