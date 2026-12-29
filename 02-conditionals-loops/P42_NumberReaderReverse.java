
import java.util.Scanner;

/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P42_NumberReaderReverse.png">
 */
public class P42_NumberReaderReverse {
    public static void main(String[] args) {
        
        int[] numbers = new int[5];
        Scanner scanner = new Scanner(System.in);
        
        int num = 0;
        
        for (int i = 0; i < 5; i++) {
            
            System.out.println("Enter a number: ");
            num = scanner.nextInt();
            numbers[i] = num;
    
        }
        
        System.out.println("The numbers (in reverse order):");
        
        for(int j = numbers.length -1 ; j >= 0; j--) {
            
            System.out.println(numbers[j]);
        }
    }
}
