package creationalPatterns.abstractFactory;

public interface CarComponentFactory {
    Engine createEngine(String type, double power);     // Создать двигатель
    Interior createInterior(String material, String color); // Создать салон
}
