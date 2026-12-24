
/**
 * <b>Content</b> array, iterate on elements
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P47_SumOfArray.png">
 */
public class P47_SumOfArray {

    public static void main(String[] args) {
        int[] array = {5, 1, 9, 4, 2};
        System.out.println(sumOfNumbersInArray(array));
    }

    public static int sumOfNumbersInArray(int[] array) {
        int sum = 0;
        
        for(int num: array) {
            
            sum += num;
        }
                
        // Returns the total sum of the elements.
        return sum;
    }
            
}
