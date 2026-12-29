
import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P04_Positivity.png">
 */
public class P04_Positivity {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Give a number:");
        int num = scan.nextInt();
        
        if (num > 0) {
            
            System.out.println("The number is positive.");
            
        }else 
            
            System.out.println("The number is not positive.");
    }
}
