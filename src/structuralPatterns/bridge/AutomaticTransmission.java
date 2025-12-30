package structuralPatterns.bridge;

public class AutomaticTransmission extends Transmission {
    private String mode; // Режим работы

    public AutomaticTransmission(Engine engine) {
        super(engine);
        this.mode = "P"; // Парковка
    }

    @Override
    public void shiftGear(int gear) {
        // Автомат не имеет ручного переключения передач
        System.out.println("Автоматическая КПП: ручное переключение не поддерживается");
    }

    public void setMode(String mode) {
        this.mode = mode;
        System.out.println("Автоматическая КПП: установлен режим " + mode +
                " (" + getModeDescription() + ")");
    }

    private String getModeDescription() {
        return switch (mode) {
            case "P" -> "Парковка";
            case "R" -> "Задний ход";
            case "N" -> "Нейтраль";
            case "D" -> "Движение";
            default -> "Неизвестный режим";
        };
    }

    @Override
    public void drive() {
        if ("D".equals(mode)) {
            System.out.println("Едем в режиме Drive с " +
                    engine.getType() + " двигателем");
        } else {
            System.out.println("Переключитесь в режим D для движения");
        }
    }
}
