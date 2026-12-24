import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators and Constants</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P38_TemperatureWarning.png"/>
 * </div>
 */
public class P38_TemperatureWarning {
	public final static int MIN_TEMPERATURE= 34;
	public final static int MAX_TEMPERATURE= 37;
	
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int temp = scanner.nextInt();
        
        if ((temp < MIN_TEMPERATURE ) || (temp > MAX_TEMPERATURE)) {
            System.out.println("true");
        }else {
            System.out.println("false");
        }
        
        

        scanner.close();
    }
}
