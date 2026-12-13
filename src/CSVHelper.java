import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVHelper {

    public static String headerLine = "";

    // CSV file se saara data read karke Record[] array mein return karta hai
    public static Record[] readCSV(String filePath) throws IOException {
        List<Record> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            headerLine = br.readLine(); // Pehli row (column names) save kar lein
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                int firstComma = line.indexOf(',');
                long id = Long.parseLong(line.substring(0, firstComma).trim());
                list.add(new Record(id, line));
            }
        }
        return list.toArray(new Record[0]);
    }

    public static void writeCSV(String filePath, Record[] records) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write(headerLine);
            bw.newLine();
            for (Record r : records) {
                bw.write(r.fullRow);
                bw.newLine();
            }
        }
    }
}