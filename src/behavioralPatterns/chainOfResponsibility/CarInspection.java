package behavioralPatterns.chainOfResponsibility;

public interface CarInspection {
    void setNext(InspectionHandler handler);
    boolean inspect(String carModel, String[] issues);
}
