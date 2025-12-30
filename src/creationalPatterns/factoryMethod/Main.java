package creationalPatterns.factoryMethod;

public class Main {
    public static void main(String[] args) {
        System.out.println("FACTORY METHOD - АВТОМОБИЛЬНЫЙ ЗАВОД 'ProAuto'\n");

        // Создаем фабрики для разных марок автомобилей
        CarFactory bmwFactory = new BmwFactory();
        CarFactory teslaFactory = new TeslaFactory();

        // Производим автомобили через фабрики

        System.out.println("\n=== ПРОИЗВОДСТВО BMW ===");
        Car bmw = bmwFactory.produceCar("X5", 2024, 60000);
        bmw.displayInfo();

        System.out.println("\n=== ПРОИЗВОДСТВО TESLA ===");
        Car tesla = teslaFactory.produceCar("Model 3", 2024, 45000);
        tesla.displayInfo();

        System.out.println("\nМашины произведены!");
    }
}
