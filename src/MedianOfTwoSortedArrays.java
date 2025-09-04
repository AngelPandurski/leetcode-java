import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers1 = Arrays.stream(scanner.nextLine().trim().split("\\s+"))
                .mapToInt(Integer::parseInt).toArray();

        int[] numbers2 = Arrays.stream(scanner.nextLine().trim().split("\\s+"))
                .mapToInt(Integer::parseInt).toArray();

        double median = findMedianSortedArrays(numbers1, numbers2);
        System.out.println(median);
    }

    public static double findMedianSortedArrays(int[] numbers1, int[] numbers2) {
        int[] mergedNumbers = IntStream
                .concat(Arrays.stream(numbers1), Arrays.stream(numbers2))
                .sorted() // ВАЖНО: сортираме след обединението
                .toArray();

        int length = mergedNumbers.length;
        if (length % 2 == 0) {
            return (mergedNumbers[length / 2 - 1] + mergedNumbers[length / 2]) / 2.0;
        } else {
            return mergedNumbers[length / 2];
        }
    }
}