package structuralPatterns.bridge;

public interface Engine {
    void start();
    void stop();
    String getType();
}
