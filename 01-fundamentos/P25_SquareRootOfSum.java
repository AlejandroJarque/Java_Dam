
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P25_SquareRootOfSum.png"/>
 * </div>
 */
public class P25_SquareRootOfSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int num1 = scanner.nextInt();
        
        int num2 = scanner.nextInt();
        
        int sum = num1 + num2;
        
        double squareRoot = Math.sqrt(sum);
        
        System.out.println(squareRoot);
        
    }
}
