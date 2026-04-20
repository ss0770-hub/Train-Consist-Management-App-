public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Array of bogie IDs (unsorted data)
        String[] bogieIds = {
                "BG101",
                "BG205",
                "BG309",
                "BG412",
                "BG550"
        };

        // Search key (can be changed for testing)
        String searchKey = "BG309";

        boolean found = false;

        System.out.println("\nSearching for Bogie ID: " + searchKey);

        // Linear Search
        for (int i = 0; i < bogieIds.length; i++) {

            if (bogieIds[i].equals(searchKey)) {
                found = true;
                System.out.println("Bogie Found ✔ at index " + i);
                break; // early termination
            }
        }

        if (!found) {
            System.out.println("Bogie Not Found ✘");
        }

        System.out.println("\nProgram continues safely ✔");
    }
}