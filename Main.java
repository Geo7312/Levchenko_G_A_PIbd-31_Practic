import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        System.out.println("========== ЗАДАНИЕ 1: Массивы ==========");

        int[] years = new int[50];
        Random random = new Random();
        for (int i = 0; i < years.length; i++) {
            years[i] = 2000 + random.nextInt(26);
        }

        System.out.println("Машины выпущенные после 2015 года:");
        for (int year : years) {
            if (year > 2015) {
                System.out.print(year + " ");
            }
        }
        System.out.println();

        double sum = 0;
        int currentYear = 2025;
        for (int year : years) {
            sum += currentYear - year;
        }
        double averageAge = sum / years.length;
        System.out.println("Средний возраст автомобилей: " + String.format("%.2f", averageAge) + " лет");


        System.out.println("\n========== ЗАДАНИЕ 2: Коллекции ==========");

        List<String> models = new ArrayList<>();
        models.add("Toyota Camry");
        models.add("BMW X5");
        models.add("Tesla Model 3");
        models.add("Toyota Camry");
        models.add("Mercedes C-Class");
        models.add("Tesla Model S");
        models.add("BMW X5");
        models.add("Audi A4");
        models.add("Honda Civic");
        models.add("Tesla Roadster");

        List<String> uniqueModels = new ArrayList<>(new LinkedHashSet<>(models));
        uniqueModels.sort(Collections.reverseOrder());

        System.out.println("Модели без дубликатов (обратный алфавитный порядок):");
        for (String model : uniqueModels) {
            System.out.println(model);
        }

        for (int i = 0; i < uniqueModels.size(); i++) {
            if (uniqueModels.get(i).contains("Tesla")) {
                uniqueModels.set(i, "ELECTRO_CAR");
            }
        }

        Set<String> modelSet = new HashSet<>(uniqueModels);
        System.out.println("\nМодели после замены Tesla и сохранения в Set:");
        for (String model : modelSet) {
            System.out.println(model);
        }


        System.out.println("\n========== ЗАДАНИЕ 3: Equals/hashCode ==========");

        Car car1 = new Car("VIN001", "Toyota Camry", "Toyota", 2020, 30000, 2250000, CarType.SEDAN);
        Car car2 = new Car("VIN002", "BMW X5", "BMW", 2022, 15000, 5400000, CarType.SUV);
        Car car3 = new Car("VIN001", "Toyota Camry copy", "Toyota", 2020, 30000, 2250000, CarType.SEDAN);
        Car car4 = new Car("VIN003", "Tesla Model 3", "Tesla", 2023, 10000, 4050000, CarType.ELECTRIC);

        HashSet<Car> carSet = new HashSet<>();
        carSet.add(car1);
        carSet.add(car2);
        carSet.add(car3);
        carSet.add(car4);

        System.out.println("Количество машин в HashSet (должно быть 3, дубликат по VIN001 не добавился): " + carSet.size());

        List<Car> sortableCars = new ArrayList<>(carSet);
        Collections.sort(sortableCars);
        System.out.println("Машины отсортированные по году (от новых к старым):");
        for (Car car : sortableCars) {
            System.out.println(car);
        }


        System.out.println("\n========== ЗАДАНИЕ 4: Stream API ==========");

        List<Car> carList = new ArrayList<>();
        carList.add(new Car("VIN010", "Toyota Camry", "Toyota", 2021, 40000, 2520000, CarType.SEDAN));
        carList.add(new Car("VIN011", "BMW X5", "BMW", 2020, 70000, 4950000, CarType.SUV));
        carList.add(new Car("VIN012", "Tesla Model 3", "Tesla", 2023, 12000, 4230000, CarType.ELECTRIC));
        carList.add(new Car("VIN013", "Audi A4", "Audi", 2019, 45000, 3150000, CarType.SEDAN));
        carList.add(new Car("VIN014", "Mercedes GLE", "Mercedes", 2022, 25000, 6480000, CarType.SUV));
        carList.add(new Car("VIN015", "Honda Civic", "Honda", 2018, 90000, 1620000, CarType.HATCHBACK));
        carList.add(new Car("VIN016", "Tesla Model S", "Tesla", 2024, 5000, 8010000, CarType.ELECTRIC));
        carList.add(new Car("VIN017", "Toyota RAV4", "Toyota", 2021, 48000, 2880000, CarType.SUV));
        carList.add(new Car("VIN018", "Kia Sportage", "Kia", 2020, 60000, 1980000, CarType.SUV));
        carList.add(new Car("VIN019", "Hyundai Tucson", "Hyundai", 2022, 30000, 2340000, CarType.SUV));

        List<Car> lowMileage = carList.stream()
                .filter(c -> c.getMileage() < 50000)
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .collect(Collectors.toList());

        System.out.println("Машины с пробегом < 50000 км, отсортированные по цене (убывание):");
        for (Car car : lowMileage) {
            System.out.println(car);
        }

        System.out.println("\nТоп-3 самые дорогие машины:");
        lowMileage.stream()
                .limit(3)
                .forEach(System.out::println);

        double averageMileage = carList.stream()
                .mapToDouble(Car::getMileage)
                .average()
                .orElse(0);
        System.out.println("\nСредний пробег всех машин: " + String.format("%.2f", averageMileage) + " км");

        Map<String, List<Car>> byManufacturer = carList.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
        System.out.println("\nМашины сгруппированные по производителю:");
        for (Map.Entry<String, List<Car>> entry : byManufacturer.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue().size() + " шт.");
        }


        System.out.println("\n========== ДОП. ЗАДАНИЕ: CarDealership ==========");

        CarDealership dealership = new CarDealership();
        Scanner scanner = new Scanner(System.in);

        for (Car car : carList) {
            dealership.addCar(car);
        }
        dealership.addCar(carList.get(0));

        boolean running = true;
        while (running) {
            System.out.println("\n--- Меню автоцентра ---");
            System.out.println("1. Добавить машину");
            System.out.println("2. Найти машины по производителю");
            System.out.println("3. Средняя цена по типу");
            System.out.println("4. Список машин по году (новые первыми)");
            System.out.println("5. Статистика по типам");
            System.out.println("6. Самая старая и новая машина");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("VIN: ");
                    String vin = scanner.nextLine();
                    System.out.print("Модель: ");
                    String model = scanner.nextLine();
                    System.out.print("Производитель: ");
                    String manufacturer = scanner.nextLine();
                    System.out.print("Год: ");
                    int year = scanner.nextInt();
                    System.out.print("Пробег (км): ");
                    double mileage = scanner.nextDouble();
                    System.out.print("Цена (руб.): ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Тип (SEDAN/SUV/ELECTRIC/HATCHBACK/COUPE/TRUCK): ");
                    CarType type = CarType.valueOf(scanner.nextLine().toUpperCase());
                    dealership.addCar(new Car(vin, model, manufacturer, year, mileage, price, type));
                    break;

                case 2:
                    System.out.print("Введите производителя: ");
                    String searchManufacturer = scanner.nextLine();
                    List<Car> found = dealership.findByManufacturer(searchManufacturer);
                    if (found.isEmpty()) {
                        System.out.println("Машины не найдены.");
                    } else {
                        for (Car car : found) {
                            System.out.println(car);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Введите тип (SEDAN/SUV/ELECTRIC/HATCHBACK/COUPE/TRUCK): ");
                    CarType searchType = CarType.valueOf(scanner.nextLine().toUpperCase());
                    double avg = dealership.averagePriceByType(searchType);
                    System.out.println("Средняя цена для " + searchType + ": " + String.format("%.2f", avg) + " руб.");
                    break;

                case 4:
                    List<Car> sorted = dealership.sortedByYearDesc();
                    for (Car car : sorted) {
                        System.out.println(car);
                    }
                    break;

                case 5:
                    Map<CarType, Long> stats = dealership.countByType();
                    System.out.println("Количество машин по типам:");
                    for (Map.Entry<CarType, Long> entry : stats.entrySet()) {
                        System.out.println(entry.getKey() + ": " + entry.getValue() + " шт.");
                    }
                    break;

                case 6:
                    Car oldest = dealership.getOldestCar();
                    Car newest = dealership.getNewestCar();
                    System.out.println("Самая старая: " + (oldest != null ? oldest : "нет машин"));
                    System.out.println("Самая новая:  " + (newest != null ? newest : "нет машин"));
                    break;

                case 0:
                    running = false;
                    System.out.println("Выход из программы.");
                    break;

                default:
                    System.out.println("Неверный пункт меню.");
            }
        }

        scanner.close();
    }
}
