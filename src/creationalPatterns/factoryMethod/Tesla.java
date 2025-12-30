package creationalPatterns.factoryMethod;

public class Tesla extends Car {

    public Tesla(String model, int year, double price) {
        this.brand = "Tesla";
        this.model = model;
        this.year = year;
        this.price = price;
    }

    @Override
    public void assemble() {
        System.out.println(">>> Собираем Tesla " + model + " с инновационными технологиями");
        System.out.println(">>> Устанавливаем электродвигатель и автопилот");
    }

    @Override
    public void testDrive() {
        System.out.println(">>> Тест-драйв Tesla " + model + ": мгновенное ускорение, бесшумная работа");
    }
}
