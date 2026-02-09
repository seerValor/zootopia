package util;

import model.Animal;
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private final String fileName;

    public FileHandler(String fileName) {
        this.fileName= fileName;
    }

    //Сохранить список живоных в файл
    public void saveToFile(List<Animal> animals) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Animal animal : animals) {
                //Сохраняем каждое животное с разделителем "|" : id|name|species...
                String line =
                        animal.getId() + "|" +
                        animal.getName() + "|" +
                        animal.getSpecies() + "|" +
                        animal.getAge() + "|" +
                        animal.getLegs() + "|" +
                        animal.getFood() + "|" +
                        animal.getCoat() + "|" +
                        animal.getArea() + "|" +
                        animal.getCreatedAt();
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Данные сохранены в файл: " + fileName);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла: " + fileName);
        }
    }

    public List<Animal> loadFromFile() {
        List<Animal> animals = new ArrayList<>();
        File file = new File(fileName);

        //Если файл отсутствует - возвращаем пустой список
        if (!file.exists()) {
            System.out.println("Файл не найдена. Будет создан новый");
            return animals;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                //Парсим строку с разделителем "|"
                String[] parts = line.split("\\|");
                if (parts.length == 8) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String species = parts[2];
                    int age = Integer.parseInt(parts[3]);
                    int legs = Integer.parseInt(parts[4]);
                    String food = parts[5];
                    String coat = parts[6];
                    String area = parts[7];
                    LocalDateTime createdAt = LocalDateTime.parse(parts[8]);
                    animals.add(new Animal(name, species, age, legs, food, coat, area, createdAt));
                }
            }
            System.out.println("Данные загружены из файла: " + fileName);
        } catch (IOException e) {
            System.out.println("Ошибка при чтении из файла: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка формата данных в файле: " + e.getMessage());
        }

        return animals;
    }
}
