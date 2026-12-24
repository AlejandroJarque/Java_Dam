
import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P11_Password.png">
 */
public class P11_Password {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Password?");
        
        String password = scan.nextLine();
        String correctPasword = "Caput Draconis";
        
        
        if(password.equals(correctPasword)) {
            
            System.out.println("Welcome!");
            
        }else {
            
            System.out.println("Off with you!");
        }

    }
}
