package structuralPatterns.proxy;

public class RealExpensiveCar implements ExpensiveCar {
    private String brand;
    private String model;
    private double price;

    public RealExpensiveCar(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        System.out.println("Загружаем дорогой автомобиль " + brand + " " + model + "...");
        simulateExpensiveLoading(); // Имитируем долгую загрузку
    }

    private void simulateExpensiveLoading() {
        try {
            Thread.sleep(2000);
            System.out.println("Автомобиль " + brand + " " + model + " загружен!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void drive() {
        System.out.println("Ведем роскошный " + brand + " " + model + " по дороге!");
    }

    @Override
    public void showSpecifications() {
        System.out.println("=== Характеристики ===");
        System.out.println("Марка: " + brand);
        System.out.println("Модель: " + model);
        System.out.println("Цена: $" + String.format("%,.0f", price));
        System.out.println("Двигатель: V8 Twin-Turbo");
        System.out.println("Мощность: 600 л.с.");
        System.out.println("Разгон 0-100: 3.5 сек");
    }

    @Override
    public double getPrice() {
        return price;
    }
}
