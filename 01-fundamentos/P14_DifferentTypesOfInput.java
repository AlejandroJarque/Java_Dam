
import java.util.Scanner;
import java.util.Locale;

/**
 * <div class="block">
 *   <strong>Reading different data</strong><br/>
 *   Program to input different data as a part of output <br/>
 *   <img src="../../../../javadoc/resources/P14_DifferentTypesOfInput.png"/>
 * </div>
 */
public class P14_DifferentTypesOfInput {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        scan.useLocale(Locale.US);
        
        System.out.println("Give a string:");
        String sent = scan.nextLine();
        
        System.out.println("Give an integer:");
        int num = scan.nextInt();
        
        System.out.println("Give a double:");
        double num2 = scan.nextDouble();
        
        System.out.println("Give a boolean:");
        boolean trueFalse = scan.nextBoolean();
        
        System.out.println("You gave the string " + sent + "\n"
                    + "You gave the integer " + num + "\n"
                    + "You gave the double " + num2 + "\n"
                    + "You gave the boolean " + trueFalse);
        
        


    }
}
