package behavioralPatterns.chainOfResponsibility;

public abstract class InspectionHandler implements CarInspection {
    protected InspectionHandler nextHandler;
    protected String inspectorName;
    protected String inspectionArea;

    public InspectionHandler(String inspectorName, String inspectionArea) {
        this.inspectorName = inspectorName;
        this.inspectionArea = inspectionArea;
    }

    @Override
    public void setNext(InspectionHandler handler) {
        this.nextHandler = handler;
    }

    protected boolean passToNext(String carModel, String[] issues) {
        if (nextHandler != null) {
            return nextHandler.inspect(carModel, issues);
        }
        return true; // Все проверки пройдены
    }

    public abstract boolean check(String carModel, String[] issues);

    @Override
    public boolean inspect(String carModel, String[] issues) {
        boolean passed = check(carModel, issues);
        if (passed && nextHandler != null) {
            return nextHandler.inspect(carModel, issues);
        }
        return passed;
    }
}
