package creationalPatterns;
import creationalPatterns.singleton.CarFactoryManager;
import creationalPatterns.factoryMethod.*;
import creationalPatterns.abstractFactory.*;
import creationalPatterns.builder.*;
import creationalPatterns.factoryMethod.Car;


public class Main {
    public static void main(String[] args) {
        System.out.println("=== АВТОМОБИЛЬНЫЙ ЗАВОД 'ProAuto' === \n");

        // 1. Singleton - Управление заводом
        //System.out.println("1. SINGLETON - УПРАВЛЕНИЕ ЗАВОДОМ");
        CarFactoryManager factoryManager = CarFactoryManager.getInstance();
        factoryManager.startFactory();

        // 2. Factory Method - Создание автомобилей разных марок
        //System.out.println("\n2. FACTORY METHOD - ПРОИЗВОДСТВО АВТОМОБИЛЕЙ");

        CarFactory bmwFactory = new BmwFactory();
        Car x5 = bmwFactory.produceCar("X5", 2024, 60000);
        x5.displayInfo();
        factoryManager.registerCarProduction();

        CarFactory teslaFactory = new TeslaFactory();
        Car model3 = teslaFactory.produceCar("Model 3", 2024, 45000);
        model3.displayInfo();
        factoryManager.registerCarProduction();

        // 3. Abstract Factory - Создание компонентов
        //System.out.println("3. ABSTRACT FACTORY - ПРОИЗВОДСТВО КОМПОНЕНТОВ");

        CarComponentFactory bmwComponents = new BmwComponentFactory();
        Engine bmwEngine = bmwComponents.createEngine("V8", 523);
        Interior bmwInterior = bmwComponents.createInterior("Кожа", "Черный");
        bmwEngine.start();
        bmwInterior.setup();

        CarComponentFactory teslaComponents = new TeslaComponentFactory();
        Engine teslaEngine = teslaComponents.createEngine("Электрический", 450);
        Interior teslaInterior = teslaComponents.createInterior("Веганская кожа", "Белый");
        teslaEngine.start();
        teslaInterior.setup();

        // 4. Builder - Конфигурация автомобилей
        //System.out.println("\n4. BUILDER - КОНФИГУРАТОР АВТОМОБИЛЕЙ");

        // Конфигурация BMW
        CarBuilder bmwBuilder = new BmwBuilder();
        CarDirector bmwDirector = new CarDirector(bmwBuilder);
        Car premiumBmw = bmwDirector.constructPremiumCar("740i", 2024, 85000);
        premiumBmw.displayInfo();
        factoryManager.registerCarProduction();

        // Конфигурация Tesla
        CarBuilder teslaBuilder = new TeslaBuilder();
        CarDirector teslaDirector = new CarDirector(teslaBuilder);
        Car mediumTesla = teslaDirector.constructMediumCar("Model Y", 2024, 50000);
        mediumTesla.displayInfo();
        factoryManager.registerCarProduction();

        // Итоги работы завода
        System.out.println("\nИТОГИ РАБОТЫ ЗАВОДА:");
        System.out.println("Всего произведено автомобилей: " + factoryManager.getTotalCarsProduced());
        factoryManager.stopFactory();
    }
}
