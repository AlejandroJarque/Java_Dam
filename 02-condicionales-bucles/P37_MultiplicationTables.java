
/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P37_MultiplicationTables.png">
 */
public class P37_MultiplicationTables {

    public static void main(String[] args) {
        final String LINES = "----------------------------";        
         
         int multiplication = 0;
         
         for(int i = 1; i <= 10; i++) {
             
             System.out.println("\n\nMultiplication Table of " + i);
             System.out.println(LINES);
             
             for(int j = 1; j <= 10; j++) {
                 
                 multiplication = i * j;
                 
                 System.out.println(i + " x " + j + " = " + multiplication);
             }
         }
        
    }
}
