// UC15: Safe Cargo Assignment Using try-catch-finally

class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) {
        super(message);
    }
}

class GoodsBogie {
    private String shape;
    private String cargo;

    public GoodsBogie(String shape) {
        this.shape = shape;
    }

    public void assignCargo(String cargoType) {
        try {
            System.out.println("\nAttempting to assign cargo: " + cargoType + " to " + shape + " bogie");

            // Validation: Unsafe combination
            if (shape.equalsIgnoreCase("Rectangular") &&
                    cargoType.equalsIgnoreCase("Petroleum")) {
                throw new CargoSafetyException("Unsafe Cargo! Petroleum cannot be assigned to Rectangular bogie.");
            }

            // Safe assignment
            this.cargo = cargoType;
            System.out.println("Cargo assigned successfully: " + cargoType);

        } catch (CargoSafetyException e) {
            // Handle exception
            System.out.println("ERROR: " + e.getMessage());

        } finally {
            // Always executes
            System.out.println("Assignment attempt completed for " + shape + " bogie.");
        }
    }

    public String getCargo() {
        return cargo;
    }
}

public class TrainConsistApp {
    public static void main(String[] args) {

        GoodsBogie rectangularBogie = new GoodsBogie("Rectangular");
        GoodsBogie cylindricalBogie = new GoodsBogie("Cylindrical");

        // Safe assignment
        cylindricalBogie.assignCargo("Petroleum");

        // Unsafe assignment (handled)
        rectangularBogie.assignCargo("Petroleum");

        // Program continues
        rectangularBogie.assignCargo("Coal");

        System.out.println("\nProgram continues safely after handling exceptions.");
    }
}