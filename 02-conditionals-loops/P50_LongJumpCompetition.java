
import java.util.Scanner;

/**
 * <b>Content</b> array, multidimensional
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P50_LongJumpCompetition.png">
 */
public class P50_LongJumpCompetition {

    public static void main(String[] args) {
        final int MAX_PARTICIPANTS = 10;
        final int DORSAL = 0, BEST_MARK = 1;

        int[][] participants = new int[MAX_PARTICIPANTS][2];
        int count = 0;
        int option;

        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println();
            System.out.println("--------------------------------");
            System.out.println("1. Register participant");
            System.out.println("2. Show list by dorsals");
            System.out.println("3. Show list by best mark");
            System.out.println("4. Exit");
            System.out.println("--------------------------------");
            System.out.print("Please enter an option: ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    if (count == MAX_PARTICIPANTS) {
                        System.out.println("List is full.");
                    } else {
                        count = addParticipant(participants, count, scanner, DORSAL, BEST_MARK);
                    }
                    break;

                case 2:
                    sortBy(participants, count, DORSAL);
                    System.out.println("LIST BY DORSAL:");
                    printParticipants(participants, count);
                    break;

                case 3:
                    sortBy(participants, count, BEST_MARK);
                    System.out.println("LIST BY BEST MARK:");
                    printParticipants(participants, count);
                    break;
            }

        } while (option != 4);

        System.out.println("Program terminated.");
    }

    public static int addParticipant(int[][] participants, int count, Scanner scanner, int DORSAL, int BEST_MARK) {

        int num_dorsal = 0;
        boolean registro;
        
        do {
            
            registro = true;
            
            System.out.println("Number of dorsal:");
            num_dorsal = scanner.nextInt();

            for (int i = 0; i < count; i++) {

                if (participants[i][DORSAL] == num_dorsal) {
                    System.out.println("Participant already registered!");
                    registro = false;
                }
            }
             
        }while (registro == false);
            
        participants[count][DORSAL] = num_dorsal;
        
        System.out.println("Best mark:");
        participants[count][BEST_MARK] = scanner.nextInt();

        System.out.println("Participant registered.");
        return count + 1;
    }

    public static void sortBy(int[][] array, int count, int field) {
        // Use Bubble Sort algorithm.
        int arrayLong = count;
        boolean swapped;

        for (int i = 0; i < arrayLong - 1; i++) {
            swapped = false;
            for (int j = 0; j < arrayLong - i - 1; j++) {
                if (array[j][field] > array[j + 1][field]) {
                    int[] temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            
            if (!swapped) {
                break;
            }
        }
    }

    public static void printParticipants(int[][] array, int count) {
        System.out.println("Dorsal, BestMark");

        for (int i = 0; i < count; i++) {
            System.out.println(array[i][0] + ", " + array[i][1]);

        }

    }
}
