package structuralPatterns.proxy;

public class CarProxy implements ExpensiveCar {
    private RealExpensiveCar realCar;
    private String brand;
    private String model;
    private double price;
    private String accessLevel; // Уровень доступа пользователя

    public CarProxy(String brand, String model, double price, String accessLevel) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.accessLevel = accessLevel;
        System.out.println("Прокси создан для " + brand + " " + model);
    }

    @Override
    public void drive() {
        if (checkAccess("drive")) {
            getRealCar().drive();
        } else {
            System.out.println("Доступ запрещен! Недостаточно прав для вождения.");
        }
    }

    @Override
    public void showSpecifications() {
        // Спецификации можно показывать всем
        getRealCar().showSpecifications();
    }

    @Override
    public double getPrice() {
        if (checkAccess("price")) {
            return getRealCar().getPrice();
        } else {
            System.out.println("Цена скрыта. Доступно только для VIP клиентов.");
            return 0;
        }
    }

    private RealExpensiveCar getRealCar() {
        if (realCar == null) {
            realCar = new RealExpensiveCar(brand, model, price);
        }
        return realCar;
    }

    private boolean checkAccess(String action) {
        return switch (action) {
            case "drive" -> "VIP".equals(accessLevel) || "Admin".equals(accessLevel);
            case "price" -> !"Basic".equals(accessLevel); // Цену не показываем базовым пользователям
            default -> false;
        };
    }
}
