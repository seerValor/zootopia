import model.Animal;
import service.ZooService;
import util.FileHandler;
import util.InputHandler;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ZooService zooService = new ZooService();
        Scanner scanner = new Scanner(System.in);
        FileHandler fileHandler = new FileHandler("zootopia.txt");
        InputHandler input = new InputHandler(scanner);
        boolean isRunning = true;


        System.out.println("=== Система управления Зоотопией ===");

        while (isRunning) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    //Добавить животное
                    boolean isValid = false;
                    String name = input.readString("Введите имя: ");
                    String species = input.readString("Введите вид животного: ");
                    int age = input.readInt("Введите возраст: ");
                    int legs = input.readInt("Введите кол-во ног/лап/плавников?: ");
                    String food = input.readString("Введите чем питается животное: ");
                    String coat = input.readString("Введите окрас: ");
                    String area = input.readString("Введите область обитания: ");
                    zooService.addAnimal(name, species, age, legs, food, coat, area);
                    break;
                case 2:
                    //Показать весь список
                    List<Animal> allAnimals = zooService.getAllAnimals();
                    if (allAnimals.isEmpty()) {
                        System.out.println("В зоопарке пока нет животных :(");
                    } else {
                        System.out.println("Список всех животных: ");
                        for (Animal animal : allAnimals) {
                            System.out.println(animal);
                        }
                    }
                    break;
                case 3:
                    //Удалить из списка
                    zooService.removeById(input.readInt("Введите ID удаляемого животного: "));
                    break;
                case 4:
                    //Выход
                    isRunning = false;
                    System.out.println("Выход из приложения");
                    break;
                default:
                    System.out.println("Неверный пункт меню");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Меню ---");
        System.out.println("1. Добавить животное в реестр");
        System.out.println("2. Показать реестр животных");
        System.out.println("3. Удалить животное из реестра");
        System.out.println("4. Выход");
        System.out.print("\nВыберите действие: ");
    }
}
