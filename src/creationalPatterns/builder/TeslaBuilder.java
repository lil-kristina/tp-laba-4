package creationalPatterns.builder;
import creationalPatterns.factoryMethod.Bmw;
import creationalPatterns.factoryMethod.Car;
import creationalPatterns.factoryMethod.Tesla;

public class TeslaBuilder implements CarBuilder {
    private String model;
    private int year;
    private double price;
    private String engineType;
    private double enginePower;
    private String interiorMaterial;
    private String interiorColor;
    private boolean hasGPS;
    private boolean hasSunroof;

    @Override
    public CarBuilder setModel(String model) {
        this.model = model;
        return this;
    }

    @Override
    public CarBuilder setYear(int year) {
        this.year = year;
        return this;
    }

    @Override
    public CarBuilder setPrice(double price) {
        this.price = price;
        return this;
    }

    @Override
    public CarBuilder setEngineType(String type) {
        this.engineType = type;
        return this;
    }

    @Override
    public CarBuilder setEnginePower(double power) {
        this.enginePower = power;
        return this;
    }

    @Override
    public CarBuilder setInteriorMaterial(String material) {
        this.interiorMaterial = material;
        return this;
    }

    @Override
    public CarBuilder setInteriorColor(String color) {
        this.interiorColor = color;
        return this;
    }

    @Override
    public CarBuilder addGPS() {
        this.hasGPS = true;
        return this;
    }

    @Override
    public CarBuilder addSunroof() {
        this.hasSunroof = true;
        return this;
    }

    @Override
    public Car build() {
        Tesla tesla = new Tesla(model, year, price);
        System.out.println(">>> Построена Tesla " + model + " с электромотором " + engineType);
        System.out.println(">>> Мощность: " + enginePower + " л.с., Салон: " + interiorMaterial);
        if (hasGPS) System.out.println(">>> Оснащена продвинутой навигационной системой");
        if (hasSunroof) System.out.println(">>> Оснащена стеклянной крышей");
        return tesla;
    }
}
