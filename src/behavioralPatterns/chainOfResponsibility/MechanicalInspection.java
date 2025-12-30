package behavioralPatterns.chainOfResponsibility;

public class MechanicalInspection extends InspectionHandler {
    public MechanicalInspection() {
        super("Механик Василий", "Механическая часть");
    }

    @Override
    public boolean check(String carModel, String[] issues) {
        System.out.println(">>> " + inspectorName + " проверяет " + inspectionArea +
                " автомобиля " + carModel);

        // Проверяем наличие механических проблем
        for (String issue : issues) {
            if (issue.contains("двигатель") || issue.contains("тормоз") ||
                    issue.contains("подвеска")) {
                System.out.println(">>> Обнаружена проблема: " + issue);
                return false;
            }
        }

        System.out.println(">>> Механическая часть в порядке");
        return true;
    }
}
