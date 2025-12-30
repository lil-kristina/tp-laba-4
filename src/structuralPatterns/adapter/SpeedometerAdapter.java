package structuralPatterns.adapter;

public class SpeedometerAdapter implements Speedometer {
    private AmericanSpeedometer americanSpeedometer;

    public SpeedometerAdapter(AmericanSpeedometer americanSpeedometer) {
        this.americanSpeedometer = americanSpeedometer;
    }

    @Override
    public double getSpeedInKmh() {
        // 1 mph = 1.60934 km/h
        return americanSpeedometer.getSpeedInMph() * 1.60934;
    }

    @Override
    public void setSpeedInKmh(double speed) {
        // Конвертируем км/ч в мили/час
        americanSpeedometer.setSpeedInMph(speed / 1.60934);
    }

    public void displayBothSpeeds() {
        System.out.println("Адаптер показывает: " +
                String.format("%.1f", getSpeedInKmh()) + " км/ч = " +
                String.format("%.1f", americanSpeedometer.getSpeedInMph()) + " миль/ч");
    }
}
