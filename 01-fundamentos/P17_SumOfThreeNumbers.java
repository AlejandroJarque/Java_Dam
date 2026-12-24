
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data <br/>
 *   <img src="../../../../javadoc/resources/P17_SumOfThreeNumbers.png"/>
 * </div>
 */
public class P17_SumOfThreeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Give the first number:");
        int num1 = scanner.nextInt();
        
        System.out.println("Give the second number:");
        int num2 = scanner.nextInt();
        
        System.out.println("Give the third number:");
        int num3 = scanner.nextInt();
        
        int sum = num1 + num2 + num3;
        
        System.out.println("The sum of the numbers is " + sum);


    }
}
