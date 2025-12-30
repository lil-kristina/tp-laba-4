package structuralPatterns.bridge;

public class ElectricEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Электрический двигатель запущен (бесшумно)");
    }

    @Override
    public void stop() {
        System.out.println("Электрический двигатель остановлен");
    }

    @Override
    public String getType() {
        return "Электрический";
    }
}
