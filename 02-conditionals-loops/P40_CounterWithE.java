
/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P40_CounterWithE.png">
 */
public class P40_CounterWithE {

    public static void main(String[] args) {
        
        for(int i = 0; i <= 9; i++) {
            
            for(int j = 0; j <= 9; j++) {
                
                for(int y = 0; y <= 9; y++) {
                    
                    for(int h = 0; h <= 9; h++) {
                        
                        if (i == 3) {
                
                            System.out.print("E");

                        }else {

                            System.out.print(i);
                        }
                        
                        if (j == 3) {
                
                            System.out.print("E");

                        }else {

                            System.out.print(j);
                        }
                        
                        if (y == 3) {
                
                            System.out.print("E");

                        }else {

                            System.out.print(y);
                        }
                        
                        if (h == 3) {
                
                            System.out.print("E");

                        }else {

                            System.out.print(h);
                        }
                        
                        System.out.println();
                        
                    }
                }
            }
        }
    }
}
