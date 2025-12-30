package creationalPatterns.abstractFactory;

public class TeslaInterior implements Interior {
    private String material;
    private String color;

    public TeslaInterior(String material, String color) {
        this.material = material;
        this.color = color;
    }

    @Override
    public void setup() {
        System.out.println(">>> Салон Tesla настроен: минималистичный и высокотехнологичный");
    }

    @Override
    public String getMaterial() {
        return material;
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public boolean hasPremiumSound() {
        return true; // Tesla с продвинутой аудиосистемой
    }
}
