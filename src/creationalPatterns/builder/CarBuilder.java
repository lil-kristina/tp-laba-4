package creationalPatterns.builder;
import creationalPatterns.factoryMethod.Car;

public interface CarBuilder {
    CarBuilder setModel(String model);          // Установить модель
    CarBuilder setYear(int year);              // Установить год
    CarBuilder setPrice(double price);         // Установить цену
    CarBuilder setEngineType(String type);     // Установить тип двигателя
    CarBuilder setEnginePower(double power);   // Установить мощность
    CarBuilder setInteriorMaterial(String material); // Установить материал салона
    CarBuilder setInteriorColor(String color); // Установить цвет салона
    CarBuilder addGPS();                       // Добавить GPS
    CarBuilder addSunroof();                   // Добавить люк
    Car build();                               // Построить автомобиль
}
