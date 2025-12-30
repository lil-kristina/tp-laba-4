package creationalPatterns.abstractFactory;

public class BmwInterior implements Interior {
    private String material;
    private String color;

    public BmwInterior(String material, String color) {
        this.material = material;
        this.color = color;
    }

    @Override
    public void setup() {
        System.out.println(">>> Салон BMW настроен: роскошный и технологичный");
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
        return true; // BMW всегда с премиальной аудиосистемой
    }
}
