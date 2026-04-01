import java.util.*;

class GoodsBogie {
    private String type;   // Cylindrical, Rectangular, etc.
    private String cargo;  // Petroleum, Coal, Grain, etc.

    // Constructor
    public GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }

    // Getters
    public String getType() {
        return type;
    }

    public String getCargo() {
        return cargo;
    }

    // Display
    public void display() {
        System.out.println(type + " Bogie carrying " + cargo);
    }
}

public class TrainConsistManagement {
    public static void main(String[] args) {

        // Step 1: Create goods bogie list
        List<GoodsBogie> goodsList = new ArrayList<>();

        goodsList.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsList.add(new GoodsBogie("Rectangular", "Coal"));
        goodsList.add(new GoodsBogie("Cylindrical", "Petroleum"));

        // Step 2: Apply safety validation using allMatch()
        boolean isSafe = goodsList.stream()
                .allMatch(b ->
                        // Rule: Cylindrical bogie must carry Petroleum
                        !b.getType().equalsIgnoreCase("Cylindrical")
                                || b.getCargo().equalsIgnoreCase("Petroleum")
                );

        // Step 3: Display result
        if (isSafe) {
            System.out.println("Train is SAFETY COMPLIANT ✅");
        } else {
            System.out.println("Train is NOT SAFE ❌");
        }

        // Step 4: Display bogies
        System.out.println("\nGoods Bogies:");
        goodsList.forEach(GoodsBogie::display);
    }
}