
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P31_Days2Weeks.png"/>
 * </div>
 */
public class P31_Days2Weeks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int num = scanner.nextInt();
        
        int weeks = num / 7;
        
        int days = num % 7;
        
        System.out.println(weeks + " weeks and " + days + " days");
        
        scanner.close();
    }
}
