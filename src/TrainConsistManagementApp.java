import java.util.Arrays;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Sorted bogie IDs (precondition for binary search)
        String[] bogieIds = {
                "BG101",
                "BG205",
                "BG309",
                "BG412",
                "BG550"
        };

        String searchKey = "BG309";

        System.out.println("\nSearching for Bogie ID: " + searchKey);

        int low = 0;
        int high = bogieIds.length - 1;
        boolean found = false;

        while (low <= high) {

            int mid = (low + high) / 2;

            int comparison = bogieIds[mid].compareTo(searchKey);

            if (comparison == 0) {
                found = true;
                System.out.println("Bogie Found ✔ at index " + mid);
                break;
            }
            else if (comparison < 0) {
                low = mid + 1; // search right half
            }
            else {
                high = mid - 1; // search left half
            }
        }

        if (!found) {
            System.out.println("Bogie Not Found ✘");
        }

        System.out.println("\nProgram continues safely ✔");
    }
}