
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P19_MultiplicationFormula.png"/>
 * </div>
 */
public class P19_MultiplicationFormula {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Give the first number:");
        int num1 = scanner.nextInt();
        
        System.out.println("Give the second number:");
        int num2 = scanner.nextInt();
        
        int multiplication = num1 * num2;
        
        System.out.println(num1 + " * " + num2 + " = " + multiplication);


    }
}
