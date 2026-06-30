import java.util.Objects;

public class Car implements Comparable<Car> {

    private String vin;
    private String model;
    private String manufacturer;
    private int year;
    private double mileage;
    private double price;
    private CarType type;

    public Car(String vin, String model, String manufacturer, int year, double mileage, double price, CarType type) {
        this.vin = vin;
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
        this.type = type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Car car = (Car) obj;
        return Objects.equals(vin, car.vin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vin);
    }

    @Override
    public int compareTo(Car other) {
        return Integer.compare(other.year, this.year);
    }

    @Override
    public String toString() {
        return "Car{vin='" + vin + "', model='" + model + "', manufacturer='" + manufacturer +
                "', year=" + year + ", mileage=" + mileage + " km, price=" + price + " руб., type=" + type + "}";
    }

    public String getVin() { return vin; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getManufacturer() { return manufacturer; }
    public int getYear() { return year; }
    public double getMileage() { return mileage; }
    public double getPrice() { return price; }
    public CarType getType() { return type; }
}
