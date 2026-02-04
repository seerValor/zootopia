package service;
import model.Animal;
import java.util.ArrayList;
import java.util.List;

public class ZooService {
    //Храним животных в списке
    private List<Animal> animals;
    private int nextId;

    public ZooService() {
        this.animals = new ArrayList<>();
        this.nextId = 1;
    }

    //Добавление животного
    public void addAnimal(String name, String species, int age, int legs, String food, String coat, String area) {
        Animal newAnimal = new Animal(nextId++, name, species, age, legs, food, coat, area);
        animals.add(newAnimal);
        System.out.println("Добавлено животное: " + newAnimal);
    }

    //Получение списка животных
    public List<Animal> getAllAnimals() {
        return new ArrayList<>(animals);
    }

    //Поиск по имени
    public Animal findAnimalByName(String name) {
        for (Animal animal : animals) {
            if (animal.getName() == name) {
                return animal;
            }
        }
        return null;
    }
}
