import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P36_IsDriver.png"/>
 * </div>
 */
public class P36_IsDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int age = scanner.nextInt();
        boolean license = scanner.nextBoolean();
        
        if ((age >= 18) && (license == true)){
            System.out.println("true");
        }else {
            System.out.println("false");
        }

        scanner.close();
    }
}
