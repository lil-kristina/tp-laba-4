import structuralPatterns.adapter.*;
import structuralPatterns.bridge.*;
import structuralPatterns.proxy.*;
import behavioralPatterns.chainOfResponsibility.*;
import behavioralPatterns.iterator.*;
import behavioralPatterns.strategy.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== АВТОМОБИЛЬНЫЙ ЗАВОД 'ProAuto' ===\n");

        // 1. Adapter - Адаптер систем измерения
        System.out.println("1. ADAPTER - АДАПТЕР СКОРОСТЕЙ");
        AmericanSpeedometer americanSpeedometer = new AmericanSpeedometer(60);
        SpeedometerAdapter adapter = new SpeedometerAdapter(americanSpeedometer);
        adapter.displayBothSpeeds();
        adapter.setSpeedInKmh(100);
        adapter.displayBothSpeeds();

        // 2. Bridge - Мост двигатель-трансмиссия
        System.out.println("\n2. BRIDGE - ДВИГАТЕЛЬ И ТРАНСМИССИЯ");

        Engine gasolineEngine = new GasolineEngine();
        Transmission manualCar = new ManualTransmission(gasolineEngine);
        manualCar.startCar();
        manualCar.shiftGear(1);
        manualCar.drive();

        Engine electricEngine = new ElectricEngine();
        Transmission automaticCar = new AutomaticTransmission(electricEngine);
        automaticCar.startCar();
        ((AutomaticTransmission) automaticCar).setMode("D");
        automaticCar.drive();

        // 3. Proxy - Прокси для дорогих автомобилей
        System.out.println("\n3. PROXY - ЗАЩИТА ДОСТУПА К АВТОМОБИЛЯМ");

        ExpensiveCar basicUserCar = new CarProxy("Ferrari", "SF90 Stradale", 500000, "Basic");
        basicUserCar.showSpecifications();
        System.out.println("Цена для базового пользователя: $" + basicUserCar.getPrice());
        basicUserCar.drive();

        System.out.println("\n--- VIP доступ ---");
        ExpensiveCar vipUserCar = new CarProxy("Lamborghini", "Aventador", 400000, "VIP");
        vipUserCar.showSpecifications();
        System.out.println("Цена для VIP: $" + vipUserCar.getPrice());
        vipUserCar.drive();

        // 4. Chain of Responsibility - Проверка автомобилей
        System.out.println("\n4. CHAIN OF RESPONSIBILITY - ПРОВЕРКА АВТОМОБИЛЕЙ");

        // Создаем цепочку проверок
        InspectionHandler mechanical = new MechanicalInspection();
        InspectionHandler electrical = new ElectricalInspection();
        InspectionHandler safety = new SafetyInspection();
        InspectionHandler quality = new QualityControl();

        // Настраиваем цепочку
        mechanical.setNext(electrical);
        electrical.setNext(safety);
        safety.setNext(quality);

        // Тестируем автомобиль с проблемами
        System.out.println("\n--- Проверка BMW X5 с проблемами ---");
        String[] bmwIssues = {"неисправность тормозов", "проблемы с проводкой"};
        boolean bmwPassed = mechanical.inspect("BMW X5", bmwIssues);
        System.out.println("Результат проверки BMW: " + (bmwPassed ? "ПРОШЕЛ" : "НЕ ПРОШЕЛ"));

        // Тестируем исправный автомобиль
        System.out.println("\n--- Проверка Tesla Y без проблем ---");
        String[] toyotaIssues = {};
        boolean toyotaPassed = mechanical.inspect("Tesla Y", toyotaIssues);
        System.out.println("Результат проверки Tesla: " + (toyotaPassed ? "ПРОШЕЛ" : "НЕ ПРОШЕЛ"));

        // 5. Iterator - Перебор автомобилей в парке
        System.out.println("\n5. ITERATOR - АВТОМОБИЛЬНЫЙ ПАРК");

        CarPark carPark = new CarPark();
        carPark.addCar(new Car("Toyota", "Camry", 2023));
        carPark.addCar(new Car("BMW", "X5", 2024));
        carPark.addCar(new Car("Tesla", "Model 3", 2024));
        carPark.addCar(new Car("Mercedes", "E-Class", 2023));

        CarIterator iterator = carPark.createIterator();
        System.out.println("Автомобили в парке (" + carPark.size() + " шт.):");
        while (iterator.hasNext()) {
            System.out.println("  - " + iterator.next());
        }

        // 6. Strategy - Стратегии вождения
        System.out.println("\n6. STRATEGY - РЕЖИМЫ ВОЖДЕНИЯ");

        CarDriver driver = new CarDriver("Алексей");
        driver.showCurrentStrategy();
        driver.driveCar();

        driver.setDrivingStrategy(new SportDrivingStrategy());
        driver.driveCar();

        driver.setDrivingStrategy(new EcoDrivingStrategy());
        driver.driveCar();
    }
}
