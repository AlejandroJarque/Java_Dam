
import java.util.Scanner;

/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P39_BurguerChain.png">
 */
public class P39_BurguerChain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int restaurants = 3;
        int days = 7;
        int burgersNumPerDay = 0;
        int burgersSum = 0;
        
        System.out.println("Weekly Burger Sales Report");
        
        for(int i = 1; i <= restaurants; i++) {
            
            System.out.println("Restaurant " + i + ":");
            
            burgersSum = 0;
            
            for (int j = 1; j <= days; j++) {
                
                System.out.println("Enter sales for day " + j + ":");
                burgersNumPerDay = scanner.nextInt();
                
                if(burgersNumPerDay < 50) {
                    
                    System.out.println(burgersNumPerDay + "!");
                    
                }else {
                    
                    System.out.println(burgersNumPerDay);
                }
                
                burgersSum += burgersNumPerDay;
                System.out.println("Total: " + burgersSum + " burgers");
            }
        }

        
        

        
    }
}
