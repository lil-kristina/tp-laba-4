package structuralPatterns.adapter;

public class AmericanSpeedometer {
    private double speedInMph;      // Скорость в милях в час

    public AmericanSpeedometer(double speedInMph) {
        this.speedInMph = speedInMph;
    }

    public double getSpeedInMph() {
        return speedInMph;
    }

    public void setSpeedInMph(double speedInMph) {
        this.speedInMph = speedInMph;
    }

    public void displaySpeed() {
        System.out.println("Speed: " + speedInMph + " mph");
    }
}
