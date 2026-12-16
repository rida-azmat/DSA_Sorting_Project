import java.util.Scanner;

public class BinarySearchProgram {

    public static int binarySearch(Record[] arr, long targetId) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid].id == targetId) {
                return mid;
            } else if (arr[mid].id < targetId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String sortedFile = "sorted_merge.csv";
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter ID to search: ");
            long targetId = sc.nextLong();

            // Sorted file read karne ka time shamil karke total time note karein[span_0](start_span)[span_0](end_span)
            long startTime = System.nanoTime();

            Record[] sortedData = CSVHelper.readCSV(sortedFile);
            int index = binarySearch(sortedData, targetId);

            long endTime = System.nanoTime();
            double totalTimeMs = (endTime - startTime) / 1_000_000.0;

            if (index != -1) {
                System.out.println("Record FOUND at sorted index " + index + ":");
                System.out.println(sortedData[index].fullRow);
            } else {
                System.out.println("Record with ID " + targetId + " NOT FOUND.");
            }

            System.out.printf("Total time (including reading sorted file): %.2f ms (%.4f seconds)%n",
                    totalTimeMs, totalTimeMs / 1000.0);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}