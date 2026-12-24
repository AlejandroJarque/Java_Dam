
import java.util.Scanner;

/**
 * <b>Content</b>: flow control, date logic (fixed 30-day months)<br/>
 * <img src="../../../../javadoc/resources/P19_NextDate.png"/>
 */
public class P19_NextDate {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);System.out.println("Enter day:");
        int day = scanner.nextInt();
        
        System.out.println("Enter month:");
        int mounth = scanner.nextInt();
        
        System.out.println("Enter year:");
        int year = scanner.nextInt();
        
        int extraDay = day + 1;
        
        if(extraDay == 31) {
            
            mounth += 1;
            extraDay = 1;
            
            if(mounth == 13) {
                
                year += 1;
                mounth = 1;
                
            }
            
        }
        
        System.out.println(extraDay + "/" + mounth + "/" + year);
        

       
    }
}
