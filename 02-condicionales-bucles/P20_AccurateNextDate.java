
import java.time.Year;
import java.util.Scanner;

/**
 * <b>Content</b> flow control, date logic with Year class <hr/><br/>
 * <img src="../../../../javadoc/resources/P20_AccurateNextDate.png">
 */
public class P20_AccurateNextDate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter day:");
        int day = scanner.nextInt();
        
        System.out.println("Enter month:");
        int mounth = scanner.nextInt();
        
        System.out.println("Enter year:");
        int year = scanner.nextInt();
        
        int extraDay = day + 1;
        boolean esBisiesto = Year.isLeap(year);
        
        
        if(extraDay >= 31 && (mounth == 4 || mounth == 6 || mounth == 9 || mounth == 11)) {
            
            mounth += 1;
            extraDay = 1;
           
                
        }else if (extraDay >= 32 && (mounth == 1 || mounth == 3 || mounth == 5 || mounth == 7 || mounth == 8 || mounth == 10 || mounth == 12)) {
                
            mounth += 1;
            extraDay = 1;

        }
        
        if(mounth == 13) {
                
            year += 1;
            mounth = 1;
            
        }
        
        if(mounth == 2) {
            
            if(extraDay > 28) {
            
                mounth += 1;
                extraDay = 1;
           
            }else if(esBisiesto && extraDay > 29) {
                
                mounth += 1;
                extraDay = 1;
            }
        }
        
        if(year == 0) {
            
            year += 1;
        }
        
        
        System.out.println(extraDay + "/" + mounth + "/" + year);
        
        
    }    
}
