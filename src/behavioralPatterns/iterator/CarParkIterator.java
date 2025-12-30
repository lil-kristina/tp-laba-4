package behavioralPatterns.iterator;

public class CarParkIterator implements CarIterator {
    private CarPark carPark;
    private int currentPosition;

    public CarParkIterator(CarPark carPark) {
        this.carPark = carPark;
        this.currentPosition = 0;
    }

    @Override
    public boolean hasNext() {
        return currentPosition < carPark.size();
    }

    @Override
    public Car next() {
        if (hasNext()) {
            Car car = carPark.getCar(currentPosition);
            currentPosition++;
            return car;
        }
        return null;
    }

    @Override
    public void reset() {
        currentPosition = 0;
    }
}
