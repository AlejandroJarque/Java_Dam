import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P32_Years2MonthsDays.png"/>
 * </div>
 */
public class P32_Years2MonthsDays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int num = scanner.nextInt();
        
        int month = num * 12;
        int days = month * 30;
        
        System.out.println(num + " years = " + month + " months = " + days + " days");
        
        
        scanner.close();
    }
}
