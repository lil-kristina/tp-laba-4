package creationalPatterns.abstractFactory;

public class BmwComponentFactory implements CarComponentFactory {

    @Override
    public Engine createEngine(String type, double power) {
        System.out.println(">>> Создаем мощный двигатель BMW");
        return new BmwEngine(type, power);
    }

    @Override
    public Interior createInterior(String material, String color) {
        System.out.println(">>> Создаем роскошный салон BMW");
        return new BmwInterior(material, color);
    }
}
