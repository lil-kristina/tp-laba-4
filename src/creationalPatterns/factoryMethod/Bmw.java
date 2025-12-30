package creationalPatterns.factoryMethod;

public class Bmw extends Car {

    public Bmw(String model, int year, double price) {
        this.brand = "BMW";
        this.model = model;
        this.year = year;
        this.price = price;
    }

    @Override
    public void assemble() {
        System.out.println(">>> Собираем BMW " + model + " с немецкой точностью");
        System.out.println(">>> Устанавливаем спортивный двигатель и премиальный салон");
    }

    @Override
    public void testDrive() {
        System.out.println(">>> Тест-драйв BMW " + model + ": отличная динамика, точное управление");
    }
}
