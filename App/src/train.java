import java.util.*;

public class train {

    public static void main(String[] args) {

        System.out.println("=== UC5: Preserve Insertion Order (LinkedHashSet) ===");

        // 🔹 Create LinkedHashSet
        LinkedHashSet<String> train = new LinkedHashSet<>();

        // 🔹 Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("Cargo");
        train.add("Guard");

        // 🔹 Add duplicate (will be ignored)
        train.add("Sleeper");

        // 🔹 Display final formation
        System.out.println("Train Formation: " + train);
    }
}