
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P23_SimpleCalculator.png"/>
 * </div>
 */
public class P23_SimpleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Give the first number:");
        int num1 = scanner.nextInt();
        
        System.out.println("Give the second number:");
        int num2 = scanner.nextInt();
        
        int sum = num1 + num2;
        int rest = num1 - num2;
        int mult = num1 * num2;
        double div = num1 / num2;
        
        System.out.println(num1 + " + " + num2 + " = " + sum + "\n"
                            + num1 + " - " + num2 + " = " + rest + "\n"
                            + num1 + " * " + num2 + " = " + mult + "\n"
                            + num1 + " / " + num2 + " = " + div);

    }
}
