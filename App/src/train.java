import java.util.*;

public class train {

    public static void main(String[] args) {

        System.out.println("=== UC6: Map Bogie to Capacity (HashMap) ===");

        // 🔹 Create HashMap
        HashMap<String, Integer> bogieCapacity = new HashMap<>();

        // 🔹 Insert data (key = bogie, value = capacity)
        bogieCapacity.put("Sleeper", 72);
        bogieCapacity.put("AC Chair", 60);
        bogieCapacity.put("First Class", 24);

        // 🔹 Display all entries
        System.out.println("Bogie Capacity Details:");

        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // 🔹 Example lookup
        System.out.println("\nCapacity of Sleeper: " + bogieCapacity.get("Sleeper"));
    }
}