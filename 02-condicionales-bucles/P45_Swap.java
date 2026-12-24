
import java.util.Scanner;

/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P45_Swap.png">
 */
public class P45_Swap {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int[] numbers = new int[5];
        numbers[0] = 1;
        numbers[1] = 3;
        numbers[2] = 5;
        numbers[3] = 7;
        numbers[4] = 9;
        
        for(int i = 0; i < numbers.length; i++) {
            
            System.out.print(numbers[i] + ",");
            
        }
   
        System.out.println("");
        
        System.out.println("Give the first number:");
        num1 = scanner.nextInt();
        
        System.out.println("Give the second number:");
        num2 = scanner.nextInt();
        
        int aux = numbers[num1];
        numbers[num1] = numbers[num2];
        numbers[num2] = aux;
        
        
        for(int j = 0; j < numbers.length; j++) {
            
            System.out.print(numbers[j] + ",");
            
        }
        
        System.out.println("");
        
        
    }

}
