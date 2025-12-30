package creationalPatterns.factoryMethod;

public class BmwFactory extends CarFactory {

    @Override
    public Car createCar(String model, int year, double price) {
        System.out.println(">>> Создаем автомобиль BMW " + model);
        return new Bmw(model, year, price);
    }
}
