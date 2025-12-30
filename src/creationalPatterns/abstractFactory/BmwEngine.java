package creationalPatterns.abstractFactory;

public class BmwEngine implements Engine {
    private String type;
    private double power;

    public BmwEngine(String type, double power) {
        this.type = type;
        this.power = power;
    }

    @Override
    public void start() {
        System.out.println(">>> Двигатель BMW запущен: мощный спортивный звук");
    }

    @Override
    public void stop() {
        System.out.println(">>> Двигатель BMW остановлен");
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
