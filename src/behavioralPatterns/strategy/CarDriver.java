package behavioralPatterns.strategy;

public class CarDriver {
    private String driverName;
    private DrivingStrategy drivingStrategy;

    public CarDriver(String driverName) {
        this.driverName = driverName;
        this.drivingStrategy = new ComfortDrivingStrategy(); // Режим по умолчанию
    }

    public void setDrivingStrategy(DrivingStrategy drivingStrategy) {
        this.drivingStrategy = drivingStrategy;
        System.out.println(">>> " + driverName + " переключился на " +
                drivingStrategy.getStrategyName());
    }

    public void driveCar() {
        System.out.println("\n>>> " + driverName + " начинает движение:");
        drivingStrategy.drive();
    }

    public void showCurrentStrategy() {
        System.out.println(">>> Текущая стратегия: " + drivingStrategy.getStrategyName());
    }
}
