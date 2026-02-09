package model;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "animals")
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "species", nullable = false, length = 100)
    private String species;

    @Column(name = "age", nullable = false)
    private int age;

    @Column(name = "legs")
    private int legs;

    @Column(name = "food")
    private String food;

    @Column(name = "coat")
    private String coat;

    @Column(name = "area")
    private String area;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public Animal() {

    }

    public Animal(String name, String species, int age, int legs, String food, String coat, String area, LocalDateTime createdAt) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.legs = legs;
        this.food = food;
        this.coat = coat;
        this.area = area;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) { this.id = id; }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }
    public void setSpecies(String species) {
        this.species = species;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public int getLegs() {
        return legs;
    }
    public void setLegs(int legs) {
        this.legs = legs;
    }

    public String getFood() {
        return food;
    }
    public void setFood(String food) {
        this.food = food;
    }

    public String getCoat() {
        return coat;
    }
    public void setCoat(String coat) {
        this.coat = coat;
    }

    public String getArea() {
        return area;
    }
    public void setArea(String area) {
        this.area = area;
    }

    public LocalDateTime getCreatedAt() {return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }


    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    @Override
    public String toString() {
        return String.format("Animal{id=%d, name='%s', species='%s', age=%d, legs=%d, food='%s', coat='%s', area='%s'",
                id, name, species, age, legs, food, coat, area);
    }
}