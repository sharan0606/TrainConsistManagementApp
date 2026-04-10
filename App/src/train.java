import java.util.*;

public class train {

    public static void main(String[] args) {

        System.out.println("=== UC3: Track Unique Bogie IDs (HashSet) ===");

        // 🔹 Create HashSet (no duplicates allowed)
        Set<String> bogieIds = new HashSet<>();

        // 🔹 Add bogie IDs (including duplicates)
        bogieIds.add("BG101");
        bogieIds.add("BG205");
        bogieIds.add("BG101"); // duplicate
        bogieIds.add("BG309");
        bogieIds.add("BG205"); // duplicate

        // 🔹 Display result
        System.out.println("Unique Bogie IDs: " + bogieIds);
    }
}