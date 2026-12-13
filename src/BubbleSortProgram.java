public class BubbleSortProgram {

    public static void bubbleSort(Record[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].id > arr[j + 1].id) {
                    Record temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;

            if (i % 50000 == 0 && i > 0) {
                System.out.println("Bubble Sort progress: " + i + " / " + n + " passes completed...");
            }
        }
    }

    public static void main(String[] args) {
        String inputFile = "application_record.csv";
        String outputFile = "sorted_bubble.csv";

        try {
            System.out.println("Reading CSV file...");
            Record[] data = CSVHelper.readCSV(inputFile);
            System.out.println("Total records loaded: " + data.length);

            System.out.println("Starting Bubble Sort (Please wait, this is the slowest and will take a few minutes)...");
            long startTime = System.nanoTime();
            bubbleSort(data);
            long endTime = System.nanoTime();

            double timeTakenMs = (endTime - startTime) / 1_000_000.0;
            System.out.printf("Bubble Sort completed in: %.2f ms (%.4f seconds)%n", timeTakenMs, timeTakenMs / 1000.0);

            System.out.println("Writing sorted data to " + outputFile + "...");
            CSVHelper.writeCSV(outputFile, data);
            System.out.println("Done! File saved successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}