
import java.util.Scanner;

/**
 * <b>Content</b> flow control, else command <hr/><br/>
 * <img src="../../../../javadoc/resources/P07_GradesAndPoints.png">
 */
public class P07_GradesAndPoints {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Give points[0-100]");
        int num = scan.nextInt();
        int num1 = 1;
        int num2 = 2;
        int num3 = 3;
        int num4 = 4;
        int num5 = 5;
        
        if (num < 0 ) {
            
            System.out.println("impossible!");
            
        }else if (num == 0 || num <= 49 ) {
            
            System.out.println("failed");
            
        }else if (num >= 50 && num <= 59 ) {
            
            System.out.println(num1);
            
        }else if (num >= 60 && num <= 69 ) {
            
            System.out.println(num2);
                    
        }else if (num >= 70 && num <= 79 ) {
            
            System.out.println(num3);
                    
        }else if (num >= 80 && num <= 89 ) {
            
            System.out.println(num4);
                    
        }else if (num >= 90 && num <= 100 ) {
            
            System.out.println(num5);
                    
        }else {
            
            System.out.println("incredible!");
        }
        
    }
}
