
import java.util.Random;

/**
 * <div class="block">
 * <strong>Generate random numbers with Random and increments
 * operator</strong><br/>
 * Program to calculate data<br/>
 * <img src="../../../../javadoc/resources/P45_WeeklySales.png"/>
 * </div>
 */
public class P45_WeeklySales {

    public static void main(String[] args) {
        Random random = new Random();
        
        int moneyWeek = 0;
        
        for(int i = 0; i < 7; i++) {
            
            int day = i + 1;
            
            int salary = random.nextInt((200 - 50) + 1) + 50;
            
            moneyWeek += salary;
            
            System.out.println("Day " + day + ": $" + salary);
        }
        
            System.out.println("Total sales this week(7 days): $"+ moneyWeek);
        
    }

}
