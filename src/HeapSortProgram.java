public class HeapSortProgram {

    public static void heapSort(Record[] arr) {
        int n = arr.length;

        //  build Max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }


        for (int i = n - 1; i > 0; i--) {
            Record temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    private static void heapify(Record[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left].id > arr[largest].id) {
            largest = left;
        }

        if (right < n && arr[right].id > arr[largest].id) {
            largest = right;
        }

        if (largest != i) {
            Record swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            heapify(arr, n, largest);
        }
    }

    public static void main(String[] args) {
        String inputFile = "application_record.csv";
        String outputFile = "sorted_heap.csv";

        try {
            System.out.println("Reading CSV file...");
            Record[] data = CSVHelper.readCSV(inputFile);
            System.out.println("Total records loaded: " + data.length);

            System.out.println("Starting Heap Sort...");
            long startTime = System.nanoTime();
            heapSort(data);
            long endTime = System.nanoTime();

            double timeTakenMs = (endTime - startTime) / 1_000_000.0;
            System.out.printf("Heap Sort completed in: %.2f ms (%.4f seconds)%n", timeTakenMs, timeTakenMs / 1000.0);

            System.out.println("Writing sorted data to " + outputFile + "...");
            CSVHelper.writeCSV(outputFile, data);
            System.out.println("Done! File saved successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}