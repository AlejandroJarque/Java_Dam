
import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P32_FromWhereToWhere.png">
 */
public class P32_FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Where to? ");
        int num1 = scanner.nextInt();
        
        System.out.println("Where from? ");
        int num2 = scanner.nextInt();
        
        
        if(num1 > num2 || num1 == num2) {
            
            for(int i = num2; i < num1 + 1; i++) {
  
            System.out.println(i);
            
            }
            
        }
        
        
    }
}
