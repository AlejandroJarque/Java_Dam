
import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P10_OddOrEven.png">
 */
public class P10_OddOrEven {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Give a number:");
        
        int num1 = scan.nextInt();
        
        if ((num1 % 2) == 0) {
            
            System.out.println("Number " + num1 + " is even.");
            
        }else {
            
            System.out.println("Number " + num1 + " is odd.");
        }

    }
}
