package creationalPatterns.builder;
import creationalPatterns.factoryMethod.Car;

public class CarDirector {
    private CarBuilder builder;

    public CarDirector(CarBuilder builder) {
        this.builder = builder;
    }

    public Car constructBasicCar(String model, int year, double price) {
        System.out.println("\n=== Строим базовую комплектацию ===");
        return builder.setModel(model)
                .setYear(year)
                .setPrice(price)
                .setEngineType("Базовый")
                .setEnginePower(120)
                .setInteriorMaterial("Ткань")
                .setInteriorColor("Черный")
                .build();
    }

    public Car constructMediumCar(String model, int year, double price) {
        System.out.println("\n=== Строим среднюю комплектацию ===");
        return builder.setModel(model)
                .setYear(year)
                .setPrice(price)
                .setEngineType("Средний")
                .setEnginePower(180)
                .setInteriorMaterial("Кожа/Ткань")
                .setInteriorColor("Серый")
                .addGPS()
                .build();
    }

    public Car constructPremiumCar(String model, int year, double price) {
        System.out.println("\n=== Строим премиальную комплектацию ===");
        return builder.setModel(model)
                .setYear(year)
                .setPrice(price)
                .setEngineType("Премиум")
                .setEnginePower(250)
                .setInteriorMaterial("Кожа")
                .setInteriorColor("Бежевый")
                .addGPS()
                .addSunroof()
                .build();
    }
}
