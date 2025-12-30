package creationalPatterns.abstractFactory;

public class TeslaEngine implements Engine {
    private String type;
    private double power;

    public TeslaEngine(String type, double power) {
        this.type = type;
        this.power = power;
    }

    @Override
    public void start() {
        System.out.println(">>> Электромотор Tesla запущен: бесшумная работа");
    }

    @Override
    public void stop() {
        System.out.println(">>> Электромотор Tesla остановлен");
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public double getPower() {
        return power;
    }
}
