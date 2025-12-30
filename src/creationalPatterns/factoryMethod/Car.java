package creationalPatterns.factoryMethod;

public abstract class Car {
    protected String brand;
    protected String model;
    protected int year;
    protected double price;

    public abstract void assemble(); //сборка автомобиля
    public abstract void testDrive();

    public void displayInfo() {
        System.out.println("Марка: " + brand + ", Модель: " + model +
                ", Год: " + year + ", Цена: $" + price);
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }
}
