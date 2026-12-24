
import java.util.Scanner;

/**
 * <b>Content</b> flow control, conditional, time logic <hr/><br/>
 * <img src="../../../../javadoc/resources/P17_NextSecond.png">
 */
public class P17_NextSecond {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter hours:");
        int hours = scanner.nextInt();
        
        System.out.println("Enter minutes:");
        int minutes = scanner.nextInt();
        
        System.out.println("Enter seconds:");
        int seconds = scanner.nextInt();
        
        int extraSecond = seconds + 1;
        
        if(extraSecond == 60) {
            
            minutes += 1;
            extraSecond = 0;
            
            if(minutes == 60) {
                
                hours += 1;
                minutes = 0;
                
                if(hours == 24) {
                    
                    hours = 0;
                }
            }
            
        }
        
        System.out.println(hours + ":" + minutes + ":" + extraSecond);
        
    }
}
