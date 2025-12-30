package behavioralPatterns.chainOfResponsibility;

public class SafetyInspection extends InspectionHandler {
    public SafetyInspection() {
        super("Инспектор безопасности Иван", "Системы безопасности");
    }

    @Override
    public boolean check(String carModel, String[] issues) {
        System.out.println(">>> " + inspectorName + " проверяет " + inspectionArea +
                " автомобиля " + carModel);

        // Проверяем наличие проблем с безопасностью
        for (String issue : issues) {
            if (issue.contains("подушка") || issue.contains("ремень") ||
                    issue.contains("ABS")) {
                System.out.println(">>> Обнаружена проблема безопасности: " + issue);
                return false;
            }
        }

        System.out.println(">>> Системы безопасности в порядке");
        return true;
    }
}
