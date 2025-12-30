package creationalPatterns.singleton;

public class Main {
    public static void main(String[] args) {
        // Получаем единственный экземпляр менеджера
        CarFactoryManager manager = CarFactoryManager.getInstance();

        // Запускаем завод
        manager.startFactory();

        // Производим автомобили
        manager.registerCarProduction();
        manager.registerCarProduction();

        // Проверяем состояние
        System.out.println("Произведено: " + manager.getTotalCarsProduced());

        // В другой части программы - тот же менеджер
        CarFactoryManager sameManager = CarFactoryManager.getInstance();
        sameManager.registerCarProduction(); // Автомобиль №3

        manager.stopFactory();
    }
}
