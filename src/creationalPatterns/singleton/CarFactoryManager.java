package creationalPatterns.singleton;

public class CarFactoryManager {
    private static CarFactoryManager instance;

    private String factoryName;
    private int totalCarsProduced;
    private boolean isFactoryRunning;

    private CarFactoryManager() {
        this.factoryName = "Автомобильный завод 'ProAuto'";
        this.totalCarsProduced = 0;
        this.isFactoryRunning = false;
        System.out.println(">>> Создан менеджер завода: " + factoryName);
    }

    public static CarFactoryManager getInstance() {
        if (instance == null) {
            instance = new CarFactoryManager();
        }
        return instance;
    }

    public void startFactory() {
        isFactoryRunning = true;
        System.out.println(">>> Завод запущен");
    }

    public void stopFactory() {
        isFactoryRunning = false;
        System.out.println(">>> Завод остановлен");
    }

    public void registerCarProduction() {
        if (isFactoryRunning) {
            totalCarsProduced++;
            System.out.println(">>> Зарегистрирован автомобиль №" + totalCarsProduced);
        }
    }

    public String getFactoryName() {
        return factoryName;
    }

    public int getTotalCarsProduced() {
        return totalCarsProduced;
    }

    public boolean isFactoryRunning() {
        return isFactoryRunning;
    }
}
