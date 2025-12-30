package structuralPatterns.bridge;

public class ManualTransmission extends Transmission {
    private int currentGear;

    public ManualTransmission(Engine engine) {
        super(engine);
        this.currentGear = 0; // Нейтральная передача
    }

    @Override
    public void shiftGear(int gear) {
        if (gear >= 0 && gear <= 5) {
            currentGear = gear;
            System.out.println("Механическая КПП: переключена на " +
                    (gear == 0 ? "нейтраль" : gear + " передачу"));
        }
    }

    @Override
    public void drive() {
        if (currentGear > 0) {
            System.out.println("Едем на " + currentGear + " передаче с " +
                    engine.getType() + " двигателем");
        } else {
            System.out.println("Включите передачу для движения");
        }
    }
}
