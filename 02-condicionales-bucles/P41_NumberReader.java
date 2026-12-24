
import java.util.Scanner;

/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P41_NumberReader.png">
 */
public class P41_NumberReader {
    public static void main(String[] args) {
        int[] numbers = new int[5];
        Scanner scanner = new Scanner(System.in);
        
        for (int i = 0; i < 5; i++) {
            
            System.out.println("Enter a number: ");
            int num = scanner.nextInt();
            numbers[i] = num;
    
        }
        
        System.out.println("The numbers are:");
        
        for(int num : numbers) {
            
            System.out.println(num);
        }
        
        
        
        

        
    }
}
