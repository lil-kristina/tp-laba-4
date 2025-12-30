package creationalPatterns.factoryMethod;

public class TeslaFactory extends CarFactory {

    @Override
    public Car createCar(String model, int year, double price) {
        System.out.println(">>> Создаем автомобиль Tesla " + model);
        return new Tesla(model, year, price);
    }
}
