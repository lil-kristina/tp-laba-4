package behavioralPatterns.iterator;

public interface CarCollection {
    CarIterator createIterator();
    void addCar(Car car);
    int size();
}
