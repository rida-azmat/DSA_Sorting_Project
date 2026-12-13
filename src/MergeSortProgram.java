public class MergeSortProgram {

    public static void mergeSort(Record[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(Record[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Record[] L = new Record[n1];
        Record[] R = new Record[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i].id <= R[j].id) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void main(String[] args) {
        String inputFile = "application_record.csv";
        String outputFile = "sorted_merge.csv";

        try {
            System.out.println("Reading CSV file...");
            Record[] data = CSVHelper.readCSV(inputFile);
            System.out.println("Total records loaded: " + data.length);

            System.out.println("Starting Merge Sort...");
            long startTime = System.nanoTime();
            mergeSort(data, 0, data.length - 1);
            long endTime = System.nanoTime();

            double timeTakenMs = (endTime - startTime) / 1_000_000.0;
            System.out.printf("Merge Sort completed in: %.2f ms (%.4f seconds)%n", timeTakenMs, timeTakenMs / 1000.0);

            System.out.println("Writing sorted data to " + outputFile + "...");
            CSVHelper.writeCSV(outputFile, data);
            System.out.println("Done! File saved successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
