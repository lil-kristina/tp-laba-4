package behavioralPatterns.chainOfResponsibility;

public class ElectricalInspection extends InspectionHandler {
    public ElectricalInspection() {
        super("Электрик Сергей", "Электрическая система");
    }

    @Override
    public boolean check(String carModel, String[] issues) {
        System.out.println(">>> " + inspectorName + " проверяет " + inspectionArea +
                " автомобиля " + carModel);

        // Проверяем наличие электрических проблем
        for (String issue : issues) {
            if (issue.contains("аккумулятор") || issue.contains("проводка") ||
                    issue.contains("электроника")) {
                System.out.println(">>> Обнаружена проблема: " + issue);
                return false;
            }
        }

        System.out.println(">>> Электрическая система в порядке");
        return true;
    }
}
