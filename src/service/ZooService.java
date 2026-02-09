package service;

import model.Animal;
import util.FileHandler;
import java.util.ArrayList;
import java.util.List;

public class ZooService {
    //Храним животных в списке
    private final List<Animal> animals;
    private int nextId;
    private final FileHandler fileHandler;

    public ZooService() {
        this.fileHandler = new FileHandler("zootopia.txt");
        this.animals = fileHandler.loadFromFile();
        this.nextId = calculateNextId();
    }

    //Вычисляем следующий ID на основе загруженных данных
    private int calculateNextId() {
        if (animals.isEmpty()) {
            return 1;
        }
        //Находим максимальный ID среди загруженных животных
        int maxId = 0;
        for (Animal animal : animals) {
            if (animal.getId() > maxId) {
                maxId = animal.getId();
            }
        }
        return maxId + 1;
    }

    //Добавление животного и сохранение в файл
    public void addAnimal(String name, String species, int age, int legs, String food, String coat, String area) {
        Animal newAnimal = new Animal(nextId++, name, species, age, legs, food, coat, area);
        animals.add(newAnimal);
        System.out.println("Добавлено животное: " + newAnimal);
        fileHandler.saveToFile(animals); //Сохраняем после добавления
    }

    //Удаляем животное и сохраняем в файл
    public void removeById (int id) {
        for (int i = 0; i < animals.size(); i++) {
            if (animals.get(i).getId() == id) {
                Animal removed = animals.remove(i);
                System.out.println("Животное удалено: " + removed);
                fileHandler.saveToFile(animals); //Сохраняем после удаления
                return;
            }
        }
        System.out.println("Животное с ID " + id + " не найдено");
    }

    //Получение списка животных
    public List<Animal> getAllAnimals() {
        return new ArrayList<>(animals);
    }

    //Поиск по имени
    public Animal findByName(String name) {
        for (Animal animal : animals) {
            if (animal.getName().equals(name)) {
                return animal;
            }
        }
        return null;
    }

    public Animal findBySpecies(String species) {
        for (Animal animal : animals) {
            if (animal.getSpecies().equals(species)) {
                return animal;
            }
        }
        return null;
    }
}
