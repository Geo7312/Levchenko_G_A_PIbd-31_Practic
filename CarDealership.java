import java.util.*;
import java.util.stream.Collectors;

public class CarDealership {

    private List<Car> cars = new ArrayList<>();

    public void addCar(Car car) {
        for (Car c : cars) {
            if (c.getVin().equals(car.getVin())) {
                System.out.println("Машина с VIN " + car.getVin() + " уже существует. Дубликат не добавлен.");
                return;
            }
        }
        cars.add(car);
        System.out.println("Машина добавлена: " + car.getModel());
    }

    public List<Car> findByManufacturer(String manufacturer) {
        return cars.stream()
                .filter(c -> c.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
    }

    public double averagePriceByType(CarType type) {
        return cars.stream()
                .filter(c -> c.getType() == type)
                .mapToDouble(Car::getPrice)
                .average()
                .orElse(0);
    }

    public List<Car> sortedByYearDesc() {
        return cars.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    public Map<CarType, Long> countByType() {
        return cars.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));
    }

    public Car getOldestCar() {
        return cars.stream()
                .min(Comparator.comparingInt(Car::getYear))
                .orElse(null);
    }

    public Car getNewestCar() {
        return cars.stream()
                .max(Comparator.comparingInt(Car::getYear))
                .orElse(null);
    }

    public List<Car> getCars() {
        return cars;
    }
}
