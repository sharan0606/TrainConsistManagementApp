import java.util.*;

public class train {

    public static void main(String[] args) {

        System.out.println("=== UC4: Maintain Ordered Train Consist (LinkedList) ===");

        // 🔹 Create LinkedList
        LinkedList<String> train = new LinkedList<>();

        // 🔹 Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("AC");
        train.add("Cargo");
        train.add("Guard");

        System.out.println("Initial Train: " + train);

        // 🔹 Insert Pantry Car at position 2
        train.add(2, "Pantry");

        System.out.println("After Adding Pantry at index 2: " + train);

        // 🔹 Remove first and last bogie
        train.removeFirst();
        train.removeLast();

        // 🔹 Final result
        System.out.println("Final Train Consist: " + train);
    }
}