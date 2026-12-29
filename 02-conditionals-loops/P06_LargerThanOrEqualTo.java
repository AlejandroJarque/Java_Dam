
import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P06_LargerThanOrEqualTo.png">
 */
public class P06_LargerThanOrEqualTo {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Give the first number:");
        int num1 = scan.nextInt();
        
        System.out.println("Give the second number:");
        int num2 = scan.nextInt();
        
        if (num1 > num2) {
            
            System.out.println("Greater number is: " + num1);
            
        }else if (num1 < num2) {
            
            System.out.println("Greater number is: " + num2);
            
        }else {
            
            System.out.println("The numbers are equal!");
        }
        
        
        
    }
}
