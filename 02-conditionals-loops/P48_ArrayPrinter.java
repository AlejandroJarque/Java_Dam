
/**
 * <b>Content</b> array, iterate on elements
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P48_ArrayPrinter.png">
 */
public class P48_ArrayPrinter {

    public static void main(String[] args) {
        int[] array = {5, 1, 3, 4, 2};
        printNeatly(array);
    }

    public static void printNeatly(int[] array) {
        
        for(int i = 0; i < array.length; i++) {
            
            System.out.print(array[i]);
            
            if(i < array.length -1 ) {
                
                System.out.print(", ");
            }
            
        }
        
        System.out.println("");
        
    }
}
