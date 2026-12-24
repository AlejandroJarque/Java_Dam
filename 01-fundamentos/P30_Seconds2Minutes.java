
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P30_Seconds2Minutes.png"/>
 * </div>
 */
public class P30_Seconds2Minutes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int seconds = scanner.nextInt();
        
        int mins = seconds / 60;
        
        int rest = seconds % 60;
        
        System.out.println(mins + " minutes and " + rest + " seconds");
        
        
        scanner.close();
    }
}
