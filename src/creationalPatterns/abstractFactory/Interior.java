package creationalPatterns.abstractFactory;

public interface Interior {
    void setup();           // Настройка салона
    String getMaterial();   // Материал отделки
    String getColor();      // Цвет салона
    boolean hasPremiumSound(); // Наличие премиальной аудиосистемы
}
