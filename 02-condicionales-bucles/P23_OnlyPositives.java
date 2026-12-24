
import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P23_OnlyPositives.png">
 */
public class P23_OnlyPositives {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int zero = 0;
        
        while(true) {
            
            System.out.println("Give a number:");
            int num = scanner.nextInt();
            
            System.out.println(Math.pow(num, 2));
            
            if (num < zero) {
                
                System.out.println("Unsuitable number");
            }
            
            
            if (num == 0) {{
                
                break;
            }
        }
        
        
    }
  }
}
