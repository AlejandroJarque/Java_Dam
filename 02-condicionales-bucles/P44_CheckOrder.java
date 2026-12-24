
import java.util.Scanner;

/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P44_CheckOrder.png">
 */
public class P44_CheckOrder {

    public static void main(String[] args) {

        int[] numbers = new int[5];
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        
        boolean increase = false;
        boolean decrease = false;
        boolean equal = false;
        boolean rand = false;
        

        for (int i = 0; i < numbers.length; i++) {

            System.out.println("Enter a number: ");
            num = scanner.nextInt();
            numbers[i] = num;
        }
        
        for(int j = 0; j < numbers.length -1; j++) {
            
            if(numbers[j] < numbers[j + 1]) {
                increase = true;
                
            }else if(numbers[j] > numbers[j + 1]) {
                decrease = true;
                
            }else {
                equal = true;
                
            }
        }
        
        
        if(increase && decrease == false) {
            
            System.out.println("Increasing sequence.");
            
        }else if(decrease && increase == false) {
            
            System.out.println("Decreasing sequence.");
            
        }else if(equal && increase == false && decrease == false) {
            
            System.out.println("All numbers are equal.");
            
        }else {
            
            System.out.println("Unordered sequence.");
        }

    }
}
