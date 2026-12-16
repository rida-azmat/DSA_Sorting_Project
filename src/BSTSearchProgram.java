import java.util.Scanner;

public class BSTSearchProgram {

    static class BSTNode {
        long id;
        String fullRow;
        BSTNode left;
        BSTNode right;

        BSTNode(Record record) {
            this.id = record.id;
            this.fullRow = record.fullRow;
        }
    }

    static class BST {
        BSTNode root;

        // Iterative insert use kiya hai taake ~438k records par recursion ki wajah se StackOverflow na ho
        void insert(Record record) {
            BSTNode newNode = new BSTNode(record);
            if (root == null) {
                root = newNode;
                return;
            }

            BSTNode current = root;
            BSTNode parent = null;

            while (current != null) {
                parent = current;
                if (record.id < current.id) {
                    current = current.left;
                } else if (record.id > current.id) {
                    current = current.right;
                } else {
                    return; // Duplicate ID ho toh skip
                }
            }

            if (record.id < parent.id) {
                parent.left = newNode;
            } else {
                parent.right = newNode;
            }
        }

        BSTNode search(long targetId) {
            BSTNode current = root;
            while (current != null) {
                if (targetId == current.id) {
                    return current;
                } else if (targetId < current.id) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            }
            return null;
        }
    }

    public static void main(String[] args) {
        String inputFile = "application_record.csv";
        Scanner scanner = new Scanner(System.in);

        try {
            Record[] data = CSVHelper.readCSV(inputFile);
            System.out.println("Total records loaded: " + data.length);

            long buildStart = System.nanoTime();
            BST bst = new BST();
            for (Record r : data) {
                bst.insert(r);
            }
            long buildEnd = System.nanoTime();
            double buildTimeMs = (buildEnd - buildStart) / 1_000_000.0;
            System.out.printf("BST build time: %.2f ms (%.4f seconds)%n", buildTimeMs, buildTimeMs / 1000.0);

            System.out.print("Enter ID to search in BST: ");
            long targetId = scanner.nextLong();

            long searchStart = System.nanoTime();
            BSTNode result = bst.search(targetId);
            long searchEnd = System.nanoTime();
            double searchTimeMs = (searchEnd - searchStart) / 1_000_000.0;

            if (result != null) {
                System.out.println("Record FOUND in BST:");
                System.out.println(result.fullRow);
            } else {
                System.out.println("Record with ID " + targetId + " NOT FOUND in BST.");
            }

            System.out.printf("BST search time: %.4f ms%n", searchTimeMs);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}