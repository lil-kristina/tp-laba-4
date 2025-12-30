package behavioralPatterns.chainOfResponsibility;

public class QualityControl extends InspectionHandler {
    public QualityControl() {
        super("Начальник ОТК Мария", "Общий контроль качества");
    }

    @Override
    public boolean check(String carModel, String[] issues) {
        System.out.println(">>> " + inspectorName + " проводит " + inspectionArea +
                " автомобиля " + carModel);

        if (issues.length > 2) {
            System.out.println(">>> Слишком много проблем для выпуска");
            return false;
        }

        System.out.println(">>> Автомобиль " + carModel + " прошел все проверки!");
        System.out.println(">>> Можем выпускать с завода!");
        return true;
    }
}
