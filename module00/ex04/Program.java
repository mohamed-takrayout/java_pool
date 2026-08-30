import java.util.Scanner;
class Program {
    private static Scanner sc = new Scanner(System.in);
    private static int maxOccurrence = 0;
    
    private static void sortArrays(char[] arr, int[] occurrences) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (occurrences[j] < occurrences[j + 1]) {
                    int tempOcc = occurrences[j];
                    occurrences[j] = occurrences[j + 1];
                    occurrences[j + 1] = tempOcc;
                    char tempChar = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tempChar;
                }
            }
        }
    }

    private static int[] getGraphHight(int[] occurrences) {
        int[] graphHight = new int[10];
        maxOccurrence = occurrences[0];
        if (maxOccurrence >= 10) {
            maxOccurrence = 10;
        }
        for (int i = 0; i < occurrences.length && i < 10; i++) {
            graphHight[i] = (int)((float) (occurrences[i] * maxOccurrence) / occurrences[0]) + 1;
        }
        return graphHight;
    }

    private static void printGraph(int[] graphHeight, char[] uniqueChars, int[] charOccurrence) {
        for (int level = graphHeight[0]; level >= 1; level--) {
            for (int i = 0; i < graphHeight.length; i++) {
                if (graphHeight[i] >= level) {
                    if (graphHeight[i] == level) {
                        System.out.printf("%2d ", charOccurrence[i]);
                    }
                    else {
                        System.out.print(" # ");
                    }
                } else {
                    System.out.print("   ");
                    break;
                }
            }
            System.out.println();
        }
        for (int i = 0; i < uniqueChars.length && i < 10; i++){
            System.out.printf("%2c ", uniqueChars[i]);
        }
        System.out.println();
    }

    public static void main() {
        String input = sc.nextLine();
        char[] charArray = input.toCharArray();
        int[] occurrences = new int[65535 + 1];
        int countUniqueChars = 0;
        for (char c : charArray) {
            occurrences[c]++;
            if (occurrences[c] > 999) {
                System.err.println("IllegalArgument");
                sc.close();
                System.exit(-1);
            }
        }
        for (int nbr: occurrences) {
            if (nbr != 0) {
                countUniqueChars++;
            }
        }
        if (countUniqueChars == 0) {
            return;
        }
        char[] uniqueChars = new char[countUniqueChars];
        int[] charOccurrence = new int[countUniqueChars];
        int j = 0;
        for (int i = 0; i < occurrences.length; i++) {
            if (occurrences[i] != 0) {
                uniqueChars[j] = (char) i;
                charOccurrence[j] = occurrences[i];
                j++;
            }
        }
        sortArrays(uniqueChars, charOccurrence);
        printGraph(getGraphHight(charOccurrence), uniqueChars, charOccurrence);
    }
}
