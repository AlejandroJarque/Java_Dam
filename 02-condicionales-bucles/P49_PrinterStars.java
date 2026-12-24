
/**
 * <b>Content</b> array, iterate on elements
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P49_PrinterStars.png">
 */
public class P49_PrinterStars {

    public static void main(String[] args) {
        int[] array = {5, 1, 3, 4, 2};
        printArrayInStars(array);
    }

    public static void printArrayInStars(int[] array) {
        
       String symbol = "*";
           
           for(int num: array) {
               
               for(int j = 1; j <= num; j++) {
                   
                   System.out.print(symbol);
               }
               
               System.out.println("");
           }
       
        
        
    }

}
