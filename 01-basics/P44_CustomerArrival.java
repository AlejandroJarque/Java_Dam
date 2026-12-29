
import java.util.Locale;
import java.util.Random;

/**
 * <div class="block">
 * <strong>Generate random numbers with Random and increments
 * operator</strong><br/>
 * Program to calculate data<br/>
 * <img src="../../../../javadoc/resources/P44_CustomerArrival.png"/>
 * </div>
 */
public class P44_CustomerArrival {

    public static void main(String[] args) {
        Random random = new Random();
        
        int sumTime = 0;
        int sumMin = 0;
        
        for(int i = 0; i < 5; i++) {
            
            int customer = i + 1;
            int randMin = random.nextInt(10) + 1;
            
            sumMin += randMin;
            
            sumTime += randMin;
            
            System.out.println("Customer " + customer + " arrived at minute: " + sumMin );
        }
        
        double finalAverage = sumTime / 5.0;
        System.out.printf(Locale.US,"Average waiting time: %.2f minutes \n",finalAverage);


        // output
        // System.out.printf(Locale.US, "Average waiting time: %.2f minutes\n", averageWait);
        
    }
}
