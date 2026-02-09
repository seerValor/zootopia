import model.Animal;
import repository.AnimalRepository;
import service.ZooService;
import util.HibernateUtil;
import util.InputHandler;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static ZooService zooService;
    private static InputHandler input;
    private static Scanner scanner;

    public static void main(String[] args) {
        initialize();
        try {
            runApplication();
        } catch (Exception e) {
            System.out.println("Критическая ошибка в приложении: " + e.getMessage());
            e.printStackTrace();
        } finally {
            shutdown();
        }
    }

    private static void initialize() {
        System.out.println("=== Инициализация ZooManager с Hibernate ===");

        scanner = new Scanner(System.in);
        input = new InputHandler(scanner);

        // Инициализируем Hibernate и создаем репозиторий
        AnimalRepository animalRepository = new AnimalRepository();
        zooService = new ZooService(animalRepository);

        System.out.println("✅ Приложение инициализировано");
        System.out.println("✅ Подключение к БД установлено");
        System.out.println("✅ Таблицы созданы/проверены");
    }

    private static void runApplication() {
        boolean isRunning = true;

        System.out.println("\n=== СИСТЕМА УПРАВЛЕНИЯ ЗООТОПИЕЙ ===");
        System.out.println("Данные загружаются из PostgreSQL");

        while (isRunning) {
            printMainMenu();
            int choice = input.readInt("Выберите действие: ");

            switch (choice) {
                case 1 -> addNewAnimal();
                case 2 -> showAllAnimals();
                case 3 -> findAnimalById();
                case 4 -> findAnimalsBySpecies();
                case 5 -> System.out.print("Обновление данных в разработке");
                case 6 -> deleteAnimal();
                case 7 -> searchAnimalsByName();
                case 8 -> {
                    isRunning = false;
                    System.out.println("Завершение работы...");
                }
                default -> System.out.println("Неверный пункт меню.");
            }
        }
    }

    private static void addNewAnimal() {
        System.out.println("\n--- ДОБАВЛЕНИЕ НОВОГО ЖИВОТНОГО ---");

        String name = input.readString("Введите имя животного: ");
        String species = input.readString("Введите вид животного: ");
        int age = input.readInt("Введите возраст животного: ");
        int legs = input.readInt("Введите кол-во конечностей: ");
        String food = input.readString("Введите чем питается: ");
        String coat = input.readString("Введите окрас животного: ");
        String area = input.readString("Введите область обитания: ");

        zooService.addAnimal(name, species, age, legs, food, coat, area);
        System.out.println("✅ Животное успешно добавлено в базу данных!");
    }

    private static void showAllAnimals() {
        System.out.println("\n--- СПИСОК ВСЕХ ЖИВОТНЫХ ---");

        List<Animal> animals = zooService.getAllAnimals();

        if (animals.isEmpty()) {
            System.out.println("В зоопарке пока нет животных.");
        } else {
            System.out.println("Всего животных в базе: " + animals.size());
            for (Animal animal : animals) {
                System.out.printf("│ %-4d │ %-20s │ %-20s │ %-4d │ %-2d | %-10s | %-20s | %-20s |\n",
                        animal.getId(),
                        animal.getName(),
                        animal.getSpecies(),
                        animal.getAge(),
                        animal.getLegs(),
                        animal.getFood(),
                        animal.getCoat(),
                        animal.getArea());
            }
        }
    }

    private static void findAnimalById() {
        System.out.println("\n--- ПОИСК ЖИВОТНОГО ПО ID ---");

        if (zooService.getAllAnimals().isEmpty()) {
            System.out.println("В зоопарке нет животных для поиска.");
            return;
        }

        int id = input.readInt("Введите ID животного: ");
        Animal animal = zooService.findById(id);
    }

    private static void findAnimalsBySpecies() {
        System.out.println("\n--- ПОИСК ЖИВОТНЫХ ПО ВИДУ ---");

        String species = input.readString("Введите вид животных: ");
        List<Animal> animals = zooService.findBySpecies(species);

        if (animals.isEmpty()) {
            System.out.println("Животных вида '" + species + "' не найдено.");
        }
    }

    private static void deleteAnimal() {
        System.out.println("\n--- УДАЛЕНИЕ ЖИВОТНОГО ---");

        List<Animal> animals = zooService.getAllAnimals();
        if (animals.isEmpty()) {
            System.out.println("В зоопарке нет животных для удаления.");
            return;
        }

        showAllAnimals(); // Показываем список для выбора

        int id = input.readInt("Введите ID животного для удаления: ");

        System.out.print("Вы уверены, что хотите удалить животное с ID " + id + "? (да/нет): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if (confirmation.equals("да") || confirmation.equals("yes") || confirmation.equals("y")) {
            boolean deleted = zooService.removeById(id);
            if (deleted) {
                System.out.println("✅ Животное успешно удалено из базы данных!");
            } else {
                System.out.println("❌ Животное с ID " + id + " не найдено.");
            }
        } else {
            System.out.println("Удаление отменено.");
        }
    }

    private static void searchAnimalsByName() {
        System.out.println("\n--- ПОИСК ЖИВОТНЫХ ПО ИМЕНИ ---");

        String searchTerm = input.readString("Введите часть имени для поиска: ");
        List<Animal> animals = zooService.findByName(searchTerm);

        if (animals.isEmpty()) {
            System.out.println("Животных с именем содержащим '" + searchTerm + "' не найдено.");
        } else {
            System.out.println("Найдено животных: " + animals.size());
            for (Animal animal : animals) {
                animal.toString();
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("ГЛАВНОЕ МЕНЮ");
        System.out.println("═".repeat(50));
        System.out.println("1. Добавить новое животное");
        System.out.println("2. Показать всех животных");
        System.out.println("3. Найти животное по ID");
        System.out.println("4. Найти животных по виду");
        System.out.println("5. Обновить данные животного");
        System.out.println("6. Удалить животное");
        System.out.println("7. Поиск животных по имени");
        System.out.println("8. Выход");
        System.out.println("═".repeat(50));
    }

    private static void shutdown() {
        System.out.println("\n=== Завершение работы приложения ===");

        if (scanner != null) {
            scanner.close();
            System.out.println("✅ Сканер закрыт");
        }

        if (zooService != null) {
            zooService.shutdown();
            System.out.println("✅ Сервисы остановлены");
        }

        HibernateUtil.shutdown();
        System.out.println("✅ Hibernate сессии закрыты");
        System.out.println("✅ Подключение к БД разорвано");
        System.out.println("\nДо свидания! Данные сохранены в PostgreSQL.");
    }
}
