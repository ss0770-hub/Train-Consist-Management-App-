import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        List<String> bogieIds = new ArrayList<>();

        // Uncomment to test with data
        // bogieIds.add("BG101");
        // bogieIds.add("BG205");

        String searchKey = "BG101";

        try {

            System.out.println("\nInitiating search for: " + searchKey);

            // State validation (fail-fast check)
            if (bogieIds.isEmpty()) {
                throw new IllegalStateException("Search Failed: No bogies available in the train consist");
            }

            boolean found = false;

            for (String id : bogieIds) {
                if (id.equals(searchKey)) {
                    found = true;
                    System.out.println("Bogie Found ✔");
                    break;
                }
            }

            if (!found) {
                System.out.println("Bogie Not Found ✘");
            }

        } catch (IllegalStateException e) {

            System.out.println("Exception Occurred: " + e.getMessage());

        }

        System.out.println("\nProgram continues safely ✔");
    }
}