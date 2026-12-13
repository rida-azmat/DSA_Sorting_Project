public class SelectionSortProgram {

    public static void selectionSort(Record[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].id < arr[minIdx].id) {
                    minIdx = j;
                }
            }
            Record temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;

            if (i % 50000 == 0 && i > 0) {
                System.out.println("Selection Sort progress: " + i + " / " + n + " rows processed...");
            }
        }
    }

    public static void main(String[] args) {
        String inputFile = "application_record.csv";
        String outputFile = "sorted_selection.csv";

        try {
            System.out.println("Reading CSV file...");
            Record[] data = CSVHelper.readCSV(inputFile);
            System.out.println("Total records loaded: " + data.length);

            System.out.println("Starting Selection Sort (Please wait, this may take a few minutes)...");
            long startTime = System.nanoTime();
            selectionSort(data);
            long endTime = System.nanoTime();

            double timeTakenMs = (endTime - startTime) / 1_000_000.0;
            System.out.printf("Selection Sort completed in: %.2f ms (%.4f seconds)%n", timeTakenMs, timeTakenMs / 1000.0);

            System.out.println("Writing sorted data to " + outputFile + "...");
            CSVHelper.writeCSV(outputFile, data);
            System.out.println("Done! File saved successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}