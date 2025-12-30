package creationalPatterns.abstractFactory;

public class TeslaComponentFactory implements CarComponentFactory {

    @Override
    public Engine createEngine(String type, double power) {
        System.out.println(">>> Создаем инновационный электромотор Tesla");
        return new TeslaEngine(type, power);
    }

    @Override
    public Interior createInterior(String material, String color) {
        System.out.println(">>> Создаем высокотехнологичный салон Tesla");
        return new TeslaInterior(material, color);
    }
}
