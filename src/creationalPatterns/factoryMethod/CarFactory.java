package creationalPatterns.factoryMethod;

public abstract class CarFactory {

    public abstract Car createCar(String model, int year, double price);

    public Car produceCar(String model, int year, double price) {
        System.out.println("\n=== Начало производства автомобиля ===");
        Car car = createCar(model, year, price);  // Используем фабричный метод
        car.assemble();
        car.testDrive();
        System.out.println("=== Производство завершено ===\n");
        return car;
    }
}
