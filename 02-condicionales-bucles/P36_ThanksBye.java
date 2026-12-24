
import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P36_ThanksBye.png">
 */
public class P36_ThanksBye {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Give numbers:");
        
        int num = 0;
        int sum = 0;
        double average = 0.0;
        int evenCount = 0;
        int oddCount = 0;
        int finalCount = 0;
        int countNumbers = 0;
        
        do {
            
            num = scanner.nextInt();
            
            if (num != -1) {
                
                countNumbers++;
                
                if(num % 2 == 0) {
                
                    evenCount++;
                
                }else {
                
                    oddCount++;
                
                }
                
                sum += num;
                finalCount = evenCount + oddCount;
               
            }
            
        }while(num != -1);
        
        average = (double) sum / finalCount;
        
        System.out.println("Thx! Bye!"); 
        System.out.println("Sum: " + sum);
        System.out.println("Numbers: " + countNumbers);
        System.out.println("Average: " + average);
        System.out.println("Even: " + evenCount); 
        System.out.println("Odd: " + oddCount); 
        
    }
}
