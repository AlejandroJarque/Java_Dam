
import java.util.Scanner;

/**
 * <b>Content</b> flow control, logical operator <hr/><br/>
 * <img src="../../../../javadoc/resources/P14_LeapYear.png">
 */
public class P14_LeapYear {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Give a year: ");
        int year = scan.nextInt();
        boolean divisiblePer4 = year % 4 == 0;
        int divisiblePer100 = 100;
        int divisiblePer400 = 400;
        
        
        if((divisiblePer4) && ((year % divisiblePer400 == 0) || (year % divisiblePer100 != 0))) {
            
            System.out.println("The year is a leap year.");
            
        }else {
            
            System.out.println("The year is not a leap year.");
        }
        
        // It is divisible by 4 AND not divisible by 100
        // OR it is divisible by 400. 
        
    }
}
