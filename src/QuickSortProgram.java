public class QuickSortProgram {

    public static void quickSort(Record[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(Record[] arr, int low, int high) {
        // Middle element ko pivot choose karna taake sorted/nearly-sorted data par StackOverflow na ho
        int mid = low + (high - low) / 2;
        Record temp = arr[mid];
        arr[mid] = arr[high];
        arr[high] = temp;

        long pivot = arr[high].id;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].id <= pivot) {
                i++;
                Record swapTemp = arr[i];
                arr[i] = arr[j];
                arr[j] = swapTemp;
            }
        }

        Record swapTemp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = swapTemp;

        return i + 1;
    }

    public static void main(String[] args) {
        String inputFile = "application_record.csv";
        String outputFile = "sorted_quick.csv";

        try {
            System.out.println("Reading CSV file...");
            Record[] data = CSVHelper.readCSV(inputFile);
            System.out.println("Total records loaded: " + data.length);

            System.out.println("Starting Quick Sort...");
            long startTime = System.nanoTime();
            quickSort(data, 0, data.length - 1);
            long endTime = System.nanoTime();

            double timeTakenMs = (endTime - startTime) / 1_000_000.0;
            System.out.printf("Quick Sort completed in: %.2f ms (%.4f seconds)%n", timeTakenMs, timeTakenMs / 1000.0);

            System.out.println("Writing sorted data to " + outputFile + "...");
            CSVHelper.writeCSV(outputFile, data);
            System.out.println("Done! File saved successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
