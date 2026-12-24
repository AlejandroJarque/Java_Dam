
import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P21_CarryOn.png">
 */
public class P21_CarryOn {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
       
        String no = "no";
        
        while (true){
            System.out.println("Shall we carry on?");
            String word = scanner.nextLine();
            
            if(word.equals(no)) {
                
                break;
            }
           
            
        }
    }
}
