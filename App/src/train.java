import java.util.*;

public class train {

    public static void main(String[] args) {

        System.out.println("=== UC2: Add Passenger Bogies ===");

        // 🔹 Create ArrayList
        List<String> bogies = new ArrayList<>();

        // 🔹 Add bogies
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        // 🔹 Display after insertion
        System.out.println("After Adding Bogies: " + bogies);

        // 🔹 Remove one bogie
        bogies.remove("AC Chair");

        System.out.println("After Removing AC Chair: " + bogies);

        // 🔹 Check existence
        if (bogies.contains("Sleeper")) {
            System.out.println("Sleeper bogie exists ✅");
        } else {
            System.out.println("Sleeper bogie does not exist ❌");
        }

        // 🔹 Final state
        System.out.println("Final Bogie List: " + bogies);
    }
}