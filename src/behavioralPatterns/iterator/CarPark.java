package behavioralPatterns.iterator;
import java.util.ArrayList;
import java.util.List;

public class CarPark implements CarCollection {
    private List<Car> cars = new ArrayList<>();

    @Override
    public CarIterator createIterator() {
        return new CarParkIterator(this);
    }

    @Override
    public void addCar(Car car) {
        cars.add(car);
    }

    @Override
    public int size() {
        return cars.size();
    }

    public Car getCar(int index) {
        if (index >= 0 && index < cars.size()) {
            return cars.get(index);
        }
        return null;
    }
}
