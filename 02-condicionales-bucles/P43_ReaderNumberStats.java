
import java.util.Scanner;
/**
 * <b>Content</b> array, get and set values
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P43_ReaderNumberStats.png">
 */
public class P43_ReaderNumberStats {
    public static void main(String[] args) {
        
        int[] numbers = new int[5];
        Scanner scanner = new Scanner(System.in);
        
        int num = 0;
        int countPositive = 0;
        int countNegative = 0;
        int count0 = 0;
        double averagePositive = 0;
        double averageNegative = 0;
        int sumPositive = 0;
        int sumNegative = 0;
        
        for (int i = 0; i < 5; i++) {
            
            System.out.println("Enter a number: ");
            num = scanner.nextInt();
            numbers[i] = num;
    
        }
        
        for(int nume : numbers) {
                
            if(nume > 0) {
                
                countPositive++;
                sumPositive += nume;
                
            }
            
            if(nume < 0) {
                
                countNegative++;
                sumNegative += nume;
                
            }
            
            if(nume == 0) {
                
                count0++;
            }
                         
        }
        
        averagePositive =(double) (averagePositive + sumPositive) / countPositive;
        averageNegative =(double) (averageNegative + sumNegative) / countNegative;
        
        
        if(countPositive == 0) {
                
                System.out.println("Cannot calculate average of positive numbers");
                
        }else {
                
                System.out.println("Average of positive numbers: " + averagePositive);
        }
            
        if(countNegative == 0) {
                
                System.out.println("Cannot calculate average of negative numbers");
                
        }else {
                
                System.out.println("Average of negative numbers: " + averageNegative);
        }
        
        System.out.println("Count of zeros: " + count0);
        
        
    }
}
