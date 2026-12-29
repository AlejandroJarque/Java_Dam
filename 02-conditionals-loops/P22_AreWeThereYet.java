
import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P22_AreWeThereYet.png">
 */
public class P22_AreWeThereYet {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int four = 4;
        
        while(true) {
            System.out.println("Give a number:");
            int num = scanner.nextInt();
            
            if(num == 4) {
                break;
            }
        }
        
       
    }
}
