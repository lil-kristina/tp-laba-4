package behavioralPatterns.iterator;

public interface CarIterator {
    boolean hasNext();
    Car next();
    void reset();
}
