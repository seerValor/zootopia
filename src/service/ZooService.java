package service;

import model.Animal;
import repository.AnimalRepository;
import java.time.LocalDateTime;
import java.util.List;

public class ZooService {
    //Храним животных в списке
    private final AnimalRepository animalRepository;

    public ZooService(AnimalRepository animalRepository) {
        this.animalRepository = new AnimalRepository();
        System.out.println("ZooService инициализирован с Hibernate");
    }

    //Добавление животного и сохранение в БД
    public void addAnimal(String name, String species, int age, int legs, String food, String coat, String area) {
        Animal newAnimal = new Animal(name, species, age, legs, food, coat, area, LocalDateTime.now());
        animalRepository.save(newAnimal);
    }

    public void updateAnimal(String name, String species, int age, int legs, String food, String coat, String area) {
        Animal updatedAnimal = new Animal(name, species, age, legs, food, coat, area, LocalDateTime.now());
        animalRepository.save(updatedAnimal);
    }

    //Удаляем животное и сохраняем в БД
    public boolean removeById (int id) {
        return animalRepository.delete(id);
    }

    //Получение списка животных
    public List<Animal> getAllAnimals() {
        return animalRepository.findAll();
    }

    //Поиск по имени
    public List<Animal> findByName(String name) {
        return animalRepository.findByNameLike(name);
    }

    //Поиск по виду
    public List<Animal> findBySpecies(String species) {
        return animalRepository.findBySpecies(species);
    }

    //Поиск по ID
    public Animal findById(int id) {
        return animalRepository.findById(id);
    }

    public void shutdown() {
        // Закрываем Hibernate
        util.HibernateUtil.shutdown();
    }
}
