package creationalPatterns.abstractFactory;

public interface Engine {
    void start();           // Запуск двигателя
    void stop();            // Остановка двигателя
    String getType();       // Тип двигателя
    double getPower();      // Мощность (л.с.)
}
