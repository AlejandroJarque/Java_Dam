
import java.util.Scanner;

/**
 * <b>Content</b> flow control, comparison operators <hr/><br/>
 * <img src="../../../../javadoc/resources/P03_Ancient.png">
 */
public class P03_Ancient {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Give a year:");
        int age = scan.nextInt();
        
        if (age < 2015) {
            
            System.out.println("Ancient history!");
        }

    }
}
